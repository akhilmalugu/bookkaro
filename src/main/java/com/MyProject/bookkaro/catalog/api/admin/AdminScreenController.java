package com.MyProject.bookkaro.catalog.api.admin;

import com.MyProject.bookkaro.catalog.api.dto.ScreenDto;
import com.MyProject.bookkaro.catalog.service.ScreenService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

        return ScreenDto.ScreenResponse.fromEntity(screenService.create(venueId, request));
    }
}
