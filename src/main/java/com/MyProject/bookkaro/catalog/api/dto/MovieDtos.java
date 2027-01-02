package com.MyProject.bookkaro.catalog.api.dto;


import com.MyProject.bookkaro.catalog.domain.Movie;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class MovieDtos {

    public record MovieRequest(
            @NotBlank(message = "title is required") String title,
            @NotBlank(message = "language is required") String language,
            String genre,
            @Min(value = 30, message = "durationMinutes must be at least 30")
            @Max(value = 300, message = "durationMinutes cannot exceed 300")
            int durationMinutes
    ){}

    public record MovieResponse(Long id, String title, String language,
                                String genre, int durationMinutes)
    {
        public static MovieResponse from(Movie m)
        {
            return new MovieResponse(m.getId(), m.getTitle(), m.getLanguage(),
                    m.getGenre(), m.getDurationMinutes());
        }
    }
}