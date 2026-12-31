package com.MyProject.bookkaro.catalog.repository;

import com.MyProject.bookkaro.catalog.domain.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen, Long> {

    List<Screen> findByVenueId(Long venueId);

    boolean existsByVenueIdAndNameIgnoreCase(Long venueId, String name);
}
