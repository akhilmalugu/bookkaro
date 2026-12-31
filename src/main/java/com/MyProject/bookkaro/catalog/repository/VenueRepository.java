package com.MyProject.bookkaro.catalog.repository;

import com.MyProject.bookkaro.catalog.domain.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface VenueRepository extends JpaRepository<Venue, Long> {

    List<Venue> findByCityIgnoreCase(String city);

    boolean existsByNameIgnoreCaseAndCityIgnoreCaseAndAddressIgnoreCase(
            String name, String city, String address);

}
