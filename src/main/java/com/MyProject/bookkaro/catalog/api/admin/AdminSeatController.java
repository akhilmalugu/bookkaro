//package com.MyProject.bookkaro.catalog.api.admin;
//
//import com.MyProject.bookkaro.catalog.api.dto.SeatDto;
//import com.MyProject.bookkaro.catalog.service.SeatService;
//import jakarta.validation.Valid;
//import org.springframework.http.HttpStatus;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/admin/venues/{venueId}/screens/{screenId}/seats")
//public class AdminSeatController {
//
//    private final SeatService seatService;
//
//    public AdminSeatController(SeatService seatService) {
//        this.seatService = seatService;
//    }
//
//    @PostMapping
//    @ResponseStatus(HttpStatus.CREATED)
//    public SeatDto.SeatResponse createSeat(
//            @PathVariable Long venueId,
//            @PathVariable Long screenId,
//            @Valid @RequestBody SeatDto.SeatRequest request
//    ) {
//        return SeatDto.SeatResponse.fromEntity(seatService.create(venueId, screenId, request));
//    }
//}
