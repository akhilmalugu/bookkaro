package com.MyProject.bookkaro.catalog.service;

import com.MyProject.bookkaro.catalog.api.dto.VenueDto;
import com.MyProject.bookkaro.catalog.domain.Venue;
import com.MyProject.bookkaro.catalog.repository.VenueRepository;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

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



    //readOnly = true: hibernate skips dirty-checking snapshots -> cheaper reads
    @Transactional(readOnly = true)
    public List<Venue> findAll(String city)
    {
        return (city == null || city.isBlank())
                ? venueRepository.findAll()
                : venueRepository.findByCityIgnoreCase(city);
    }

    @Transactional(readOnly = true)
    public Venue getById(Long id)
    {
        //findById returns Optional<Venue> - the box that FORCES us to
        //handle "not found". the 404 travels to the advice (rung 2).
        return venueRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "venue %d not found".formatted(id)));
    }

    @Transactional
    public Venue update(Long id, VenueDto.VenueRequest request)
    {
        Venue venue = getById(id);      //loaded INSIDE the transaction -> managed
        venue.updateDetails(request.name(), request.city(), request.address());
        return venue;                   //NO save() call - DIRTY CHECKING writes
        //the UPDATE at commit (session 3)
    }

    @Transactional
    public void delete(Long id)
    {
        venueRepository.delete(getById(id)); //getById gives the 404 for free
    }
}
