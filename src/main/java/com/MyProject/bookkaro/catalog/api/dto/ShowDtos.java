package com.MyProject.bookkaro.catalog.api.dto;


import com.MyProject.bookkaro.catalog.domain.Show;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class ShowDtos {

    public record ShowRequest(
            @NotNull(message = "screenId is required") Long screenId,
            @NotNull(message = "movieId is required") Long movieId,
            @NotNull(message = "startTime is required") LocalDateTime startTime,
            @Min(value = 1, message = "priceInr must be positive") int priceInr
    ){}

    //one flat record with everything a listing card needs - the client
    //should never have to make 4 calls to render one row
    public record ShowResponse(Long id,
                               Long movieId, String movieTitle, String language,
                               Long venueId, String venueName, String city,
                               Long screenId, String screenName,
                               LocalDateTime startTime, LocalDateTime endTime,
                               int priceInr)
    {
        public static ShowResponse from(Show s)
        {
            //safe ONLY because our repo queries 'join fetch' screen,
            //venue and movie - otherwise each getter here could fire a
            //lazy-load query per show (the N+1 problem, session 8)
            return new ShowResponse(s.getId(),
                    s.getMovie().getId(), s.getMovie().getTitle(), s.getMovie().getLanguage(),
                    s.getScreen().getVenue().getId(), s.getScreen().getVenue().getName(),
                    s.getScreen().getVenue().getCity(),
                    s.getScreen().getId(), s.getScreen().getName(),
                    s.getStartTime(), s.getEndTime(),
                    s.getPriceInr());
        }
    }
}