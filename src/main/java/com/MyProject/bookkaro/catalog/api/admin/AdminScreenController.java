package com.MyProject.bookkaro.catalog.api.admin;

import com.MyProject.bookkaro.catalog.api.dto.ScreenDto;
import com.MyProject.bookkaro.catalog.service.ScreenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/venues/{venueId}/screens")
public class AdminScreenController {

    private final ScreenService screenService;

    public AdminScreenController(ScreenService screenService) {
        this.screenService = screenService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ScreenDto.ScreenResponse createScreen( @PathVariable Long venueId,
            @Valid @RequestBody ScreenDto.ScreenRequest request
    ) {

        return ScreenDto.ScreenResponse.from(screenService.create(venueId, request));
    }


    @GetMapping
    public List<ScreenDto.ScreenResponse> list(@PathVariable Long venueId) {
        return screenService.findByVenue(venueId).stream()
                .map(ScreenDto.ScreenResponse::from)
                .toList();
    }

    @GetMapping("/{screenId}/seats")
    public List<ScreenDto.SeatResponse> seats(@PathVariable Long venueId, @PathVariable Long screenId) {
        return screenService.seatsOfScreen(screenId).stream()
                .map(ScreenDto.SeatResponse::from)
                .toList();
    }
}
