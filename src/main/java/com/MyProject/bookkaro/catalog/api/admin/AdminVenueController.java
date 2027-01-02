package com.MyProject.bookkaro.catalog.api.admin;


import com.MyProject.bookkaro.catalog.api.dto.VenueDto;
import com.MyProject.bookkaro.catalog.service.VenueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/venues")
public class AdminVenueController {



    private final VenueService venueService;


    public AdminVenueController(VenueService venueService) {
        this.venueService = venueService;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VenueDto.VenueResponse createVenue(@Valid @RequestBody VenueDto.VenueRequest request) {
        // add header for admin key
        return VenueDto.VenueResponse.from(venueService.create(request));
    }



    //GET ALL API - optional ?city= filter
    @GetMapping
    public List<VenueDto.VenueResponse> list(
            @RequestParam(required = false) String city)
    {
        return venueService.findAll(city).stream()
                .map(VenueDto.VenueResponse::from)
                .toList();
    }

    //GET BY ID API - unknown id -> service throws 404 -> advice answers
    @GetMapping("/{id}")
    public VenueDto.VenueResponse get(@PathVariable Long id)
    {
        return VenueDto.VenueResponse.from(venueService.getById(id));
    }

    //UPDATE API
    @PutMapping("/{id}")
    public VenueDto.VenueResponse update(@PathVariable Long id,
                                          @Valid @RequestBody VenueDto.VenueRequest request)
    {
        return VenueDto.VenueResponse.from(venueService.update(id, request));
    }

    //DELETE API - 204 = "done, nothing to say"
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id)
    {
        venueService.delete(id);
    }

}
