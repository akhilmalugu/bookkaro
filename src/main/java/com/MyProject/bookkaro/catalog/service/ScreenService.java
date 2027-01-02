package com.MyProject.bookkaro.catalog.service;

import com.MyProject.bookkaro.catalog.api.dto.ScreenDto;
import com.MyProject.bookkaro.catalog.domain.Screen;
import com.MyProject.bookkaro.catalog.domain.Seat;
import com.MyProject.bookkaro.catalog.domain.Venue;
import com.MyProject.bookkaro.catalog.repository.ScreenRepository;
import com.MyProject.bookkaro.catalog.repository.SeatRepository;
import com.MyProject.bookkaro.catalog.repository.VenueRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final VenueRepository venueRepository;
    private final SeatRepository seatRepository;
    private SeatService seatService;
    private  final VenueService venueService;

    public ScreenService(ScreenRepository screenRepository, VenueRepository venueRepository, SeatRepository seatRepository, SeatService seatService, VenueService venueService) {
        this.screenRepository = screenRepository;
        this.venueRepository = venueRepository;
        this.seatRepository = seatRepository;
        this.seatService = seatService;
        this.venueService = venueService;
    }

    @Transactional
    public Screen create(Long venueId, ScreenDto.ScreenRequest request) {
        Venue venue = venueRepository.findById(venueId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Venue not found: " + venueId
                ));

        if(screenRepository.existsByVenueIdAndNameIgnoreCase(venueId, request.name())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Screen with name '" + request.name() + "' already exists in venue: " + venueId
            );
        }


        Screen screen= screenRepository.save(new Screen(venue, request.name(), request.rowCount(),request.seatsPerRow()));

        seatService.create(screen, request.rowCount(), request.seatsPerRow());
        

        return screen;
    }

    @Transactional(readOnly = true)
    public List<Screen> findByVenue(Long venueId) {
        venueService.getById(venueId); //404 if the venue itself is missing
        return screenRepository.findByVenueId(venueId);
    }

    @Transactional(readOnly = true)
    public Screen getById(Long id) {
        return screenRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "screen %d not found".formatted(id)));
    }

    @Transactional(readOnly = true)
    public List<Seat> seatsOfScreen(Long screenId) {
        return seatRepository.findByScreenIdOrderByRowLabelAscSeatNumberAsc(screenId);
    }
}
