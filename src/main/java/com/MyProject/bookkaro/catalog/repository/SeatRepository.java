package com.MyProject.bookkaro.catalog.repository;

import com.MyProject.bookkaro.catalog.domain.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {

    List<Seat> findByScreenId(Long screenId);

    List<Seat> findByScreenIdOrderByRowLabelAscSeatNumberAsc(Long screenId);

    boolean existsByScreenIdAndRowLabelAndSeatNumber(Long screenId, String rowLabel, int seatNumber);
}
