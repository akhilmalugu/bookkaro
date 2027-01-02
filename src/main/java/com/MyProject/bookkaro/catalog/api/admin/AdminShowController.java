package com.MyProject.bookkaro.catalog.api.admin;


import com.MyProject.bookkaro.catalog.api.dto.ShowDtos;
import com.MyProject.bookkaro.catalog.service.ShowService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/shows")
public class AdminShowController {

    private final ShowService showService;

    public AdminShowController(ShowService showService) {
        this.showService = showService;
    }

    //creating a show also generates its seat inventory (ShowCreatedEvent ->
    //booking module). overlapping slot on the same screen -> 409.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ShowDtos.ShowResponse create(
            @Valid @RequestBody ShowDtos.ShowRequest request) {
        //re-fetch with details so the response DTO has venue/movie names
        //without lazy-loading surprises
        return ShowDtos.ShowResponse.from(
                showService.getByIdWithDetails(showService.create(request).getId()));
    }
}