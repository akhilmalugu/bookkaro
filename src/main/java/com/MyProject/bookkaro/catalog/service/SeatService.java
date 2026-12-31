package com.MyProject.bookkaro.catalog.service;

import com.MyProject.bookkaro.catalog.api.dto.ScreenDto;
import com.MyProject.bookkaro.catalog.api.dto.SeatDto;
import com.MyProject.bookkaro.catalog.domain.Screen;
import com.MyProject.bookkaro.catalog.domain.Seat;
import com.MyProject.bookkaro.catalog.domain.SeatCategory;
import com.MyProject.bookkaro.catalog.repository.ScreenRepository;
import com.MyProject.bookkaro.catalog.repository.SeatRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenRepository screenRepository;

    public SeatService(SeatRepository seatRepository, ScreenRepository screenRepository) {
        this.seatRepository = seatRepository;
        this.screenRepository = screenRepository;
    }

    @Transactional(propagation = Propagation.REQUIRED)
    public void create(Screen screen, int rows, int perRow){
        List<Seat> seats = new ArrayList<>();
        for (int row = 0; row < rows; row++) {
            char rowLabel = (char) ('A' + row);
            for (int seatNumber = 1; seatNumber <= perRow; seatNumber++) {
                seats.add(new Seat(screen, String.valueOf(rowLabel), seatNumber));
            }
        }
        seatRepository.saveAll(seats);

    }

}
