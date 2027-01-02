package com.MyProject.bookkaro.catalog.api.dto;

import com.MyProject.bookkaro.catalog.domain.Screen;
import com.MyProject.bookkaro.catalog.domain.Seat;
import jakarta.validation.constraints.*;

public final class ScreenDto {

    private ScreenDto() {
    }

    public record ScreenRequest(

            @NotBlank @Size(max = 50) String name,
            @Max(value = 50, message = "Seats per row must be at most 50")
            int seatsPerRow,
            @Min(value = 1, message = "Number of rows must be at least 1")
            int rowCount
    ) {
    }

    public record ScreenResponse(long id, long venueId, String name, int seatsPerRow, int rowCount) {

        public static ScreenResponse from(Screen screen) {
            return new ScreenResponse(
                    screen.getId(),
                    screen.getVenue().getId(),
                    screen.getName(),
                    screen.getSeatsPerRow(),
                    screen.getRowCount() * screen.getSeatsPerRow()
            );
        }
    }

    public record SeatResponse(Long id, String rowLabel, int seatNumber, String label) {
        public static SeatResponse from(Seat s) {
            return new SeatResponse(s.getId(), s.getRowLabel(), s.getSeatNumber(), s.label());
        }
    }
}
