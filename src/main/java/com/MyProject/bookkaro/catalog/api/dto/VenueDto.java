package com.MyProject.bookkaro.catalog.api.dto;

import jakarta.validation.constraints.NotNull;

public class VenueDto {


    public record  VenueRequest(@NotNull String name, @NotNull String city, String address) {

    }

    public record VenueResponse(long id, String name, String city, String address) {

        public static VenueResponse fromEntity(com.MyProject.bookkaro.catalog.domain.Venue venue) {
            return new VenueResponse(venue.getId(), venue.getName(), venue.getCity(), venue.getAddress());
        }
    }
}
