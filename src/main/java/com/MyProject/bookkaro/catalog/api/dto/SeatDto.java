package com.MyProject.bookkaro.catalog.api.dto;

import com.MyProject.bookkaro.catalog.domain.Seat;
import com.MyProject.bookkaro.catalog.domain.SeatCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public final class SeatDto {

    private SeatDto() {
    }

    public record SeatRequest(
            @NotBlank @Size(max = 5) String rowLabel,
            @Positive int number
    ) {
    }

    public record SeatResponse(
            long id,
            long screenId,
            String rowLabel,
            int number
    ) {

        public static SeatResponse fromEntity(Seat seat) {
            return new SeatResponse(
                    seat.getId(),
                    seat.getScreen().getId(),
                    seat.getRowLabel(),
                    seat.getSeatNumber()

            );
        }
    }
}
