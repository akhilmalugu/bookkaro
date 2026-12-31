package com.MyProject.bookkaro.catalog.service;

import com.MyProject.bookkaro.catalog.api.dto.VenueDto;
import com.MyProject.bookkaro.catalog.domain.Venue;
import com.MyProject.bookkaro.catalog.repository.VenueRepository;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class VenueService
{


    private final VenueRepository venueRepository;


    public VenueService(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }


    @Transactional
    public Venue create(VenueDto.VenueRequest request) {
        Venue venue = new Venue(request.name(), request.city(), request.address());
        return venueRepository.save(venue);
    }
}
