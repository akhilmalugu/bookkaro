package com.MyProject.bookkaro.catalog.service;


import com.MyProject.bookkaro.catalog.api.dto.MovieDtos;
import com.MyProject.bookkaro.catalog.domain.Movie;
import com.MyProject.bookkaro.catalog.repository.MovieRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

//deliberately the simplest service in the project - the venue pattern,
//third time. by now this file should feel BORING. boring is the goal.
@Service
public class MovieService {

    private static final Logger log = LoggerFactory.getLogger(MovieService.class);

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Transactional
    public Movie create(MovieDtos.MovieRequest request) {
        if (movieRepository.existsByTitleIgnoreCaseAndLanguageIgnoreCase(
                request.title(), request.language())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "movie '" + request.title() + "' (" + request.language() + ") already exists");
        }
        Movie movie = movieRepository.save(new Movie(request.title(),
                request.language(), request.genre(), request.durationMinutes()));
        log.info("movie created id={}", movie.getId());
        return movie;
    }

    @Transactional(readOnly = true)
    public List<Movie> findAll() {
        return movieRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Movie getById(Long id) {
        return movieRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "movie %d not found".formatted(id)));
    }

    @Transactional
    public Movie update(Long id, MovieDtos.MovieRequest request) {
        Movie movie = getById(id);
        movie.updateDetails(request.title(), request.language(),
                request.genre(), request.durationMinutes());
        return movie; //dirty checking writes the UPDATE
    }

    @Transactional
    public void delete(Long id) {
        movieRepository.delete(getById(id));
    }
}