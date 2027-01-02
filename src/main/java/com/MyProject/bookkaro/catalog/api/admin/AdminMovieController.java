package com.MyProject.bookkaro.catalog.api.admin;


import com.MyProject.bookkaro.catalog.api.dto.MovieDtos;
import com.MyProject.bookkaro.catalog.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//the venue controller pattern, verbatim. when the third controller looks
//exactly like the first two, the architecture is doing its job.
@RestController
@RequestMapping("/admin/movies")
public class AdminMovieController {

    private final MovieService movieService;

    public AdminMovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovieDtos.MovieResponse create(
            @Valid @RequestBody MovieDtos.MovieRequest request) {
        return MovieDtos.MovieResponse.from(movieService.create(request));
    }

    @GetMapping
    public List<MovieDtos.MovieResponse> list() {
        return movieService.findAll().stream()
                .map(MovieDtos.MovieResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public MovieDtos.MovieResponse get(@PathVariable Long id) {
        return MovieDtos.MovieResponse.from(movieService.getById(id));
    }

    @PutMapping("/{id}")
    public MovieDtos.MovieResponse update(@PathVariable Long id,
            @Valid @RequestBody MovieDtos.MovieRequest request) {
        return MovieDtos.MovieResponse.from(movieService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        movieService.delete(id);
    }
}