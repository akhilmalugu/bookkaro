package com.MyProject.bookkaro.catalog.api.admin;


import com.MyProject.bookkaro.catalog.api.dto.VenueDto;
import com.MyProject.bookkaro.catalog.service.VenueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/admin")
public class AdminVenueController {



    private final VenueService venueService;


    public AdminVenueController(VenueService venueService) {
        this.venueService = venueService;
    }


    @PostMapping("/venues")
    @ResponseStatus(HttpStatus.CREATED)
    public VenueDto.VenueResponse createVenue(@Valid @RequestBody VenueDto.VenueRequest request) {
        // add header for admin key
        return VenueDto.VenueResponse.fromEntity(venueService.create(request));
    }

}
