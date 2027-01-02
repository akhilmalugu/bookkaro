package com.MyProject.bookkaro.catalog.service;


import com.MyProject.bookkaro.catalog.api.dto.ShowDtos;
import com.MyProject.bookkaro.catalog.domain.Movie;
import com.MyProject.bookkaro.catalog.domain.Screen;
import com.MyProject.bookkaro.catalog.domain.Show;
import com.MyProject.bookkaro.catalog.repository.ShowRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ShowService {

    private static final Logger log = LoggerFactory.getLogger(ShowService.class);

    //a screen needs cleaning between shows - part of the overlap window
    private static final int CLEANUP_BUFFER_MINUTES = 20;

    private final ShowRepository showRepository;
    private final ScreenService screenService;
    private final MovieService movieService;
   // private final ApplicationEventPublisher events;

    public ShowService(ShowRepository showRepository,
                       ScreenService screenService,
                       MovieService movieService,
                       ApplicationEventPublisher events) {
        this.showRepository = showRepository;
        this.screenService = screenService;
        this.movieService = movieService;

    }

    @Transactional
    public Show create(ShowDtos.ShowRequest request) {
        Screen screen = screenService.getById(request.screenId()); //404s for free
        Movie movie = movieService.getById(request.movieId());

        if (request.startTime().isBefore(LocalDateTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "startTime must be in the future");
        }

        //end = start + movie runtime + cleanup buffer. stored in the row
        //because the overlap check below needs it IN SQL.
        LocalDateTime endTime = request.startTime()
                .plusMinutes(movie.getDurationMinutes() + CLEANUP_BUFFER_MINUTES);

        //THE range-overlap rule: [aStart,aEnd) and [bStart,bEnd) overlap
        //exactly when aStart < bEnd AND aEnd > bStart. 409 = "your request
        //is fine, it just CONFLICTS with what already exists" - the same
        //status family as the duplicate venue.
        if (showRepository.existsByScreenIdAndStartTimeLessThanAndEndTimeGreaterThan(
                screen.getId(), endTime, request.startTime())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "this screen already has a show overlapping that time slot");
        }

        //shows and seats commit together
        //if any failure in between, show and seat both will not get created
        //rollback will happen
        Show show = showRepository.save(new Show(screen, movie,
                request.startTime(), endTime, request.priceInr()));


        //publish event to booking inventory
        //the listener runs this in same transaction
//        events.publishEvent(new ShowCreatedEvent(show.getId(),
//                screen.getId(),
//                request.priceInr()));
//
//        log.info("show created id={} screen={} movie={} start={}",
//                show.getId(), screen.getId(), movie.getId(), request.startTime());
        return show;
    }

    //public browse: all filters optional. a date filter becomes a
    //[dayStart, nextDay) range - never compare "the date part" in SQL.
    @Transactional(readOnly = true)
    public List<Show> search(String city, Long movieId, LocalDate date) {
        LocalDateTime fromTime = (date == null) ? null : date.atStartOfDay();
        LocalDateTime toTime = (date == null) ? null : date.plusDays(1).atStartOfDay();
        return showRepository.search(city, movieId, fromTime, toTime);
    }

    @Transactional(readOnly = true)
    public Show getByIdWithDetails(Long id) {
        return showRepository.findByIdWithDetails(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "show %d not found".formatted(id)));
    }
}