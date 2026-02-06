package com.mtb.admin_service.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mtb.admin_service.dto.request.SeatRequestDTO;
import com.mtb.admin_service.service.AdminService;
import com.mtb.admin_service.utils.BaseResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/seats")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class SeatController {

    private final AdminService adminService;

    /* =====================================================
       CREATE SEATS FOR SHOWTIME
    ===================================================== */

    @PostMapping("/showtime/{showtimeId}")
    public ResponseEntity<BaseResponse> createSeats(
            @PathVariable Long showtimeId,
            @RequestBody @Valid List<SeatRequestDTO> request) {

        BaseResponse response =
                adminService.createSeats(showtimeId, request);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    /* =====================================================
       GET SEATS BY SHOWTIME
       → used by seat selection screen
    ===================================================== */

    @GetMapping("/showtime/{showtimeId}")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<BaseResponse> getSeatsByShowtime(
            @PathVariable Long showtimeId) {

        BaseResponse response =
                adminService.getSeatsByShowtime(showtimeId);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    /* =====================================================
       🔥 NEW API – GET SINGLE SEAT BY ID
       → used by Booking Service to get REAL seatNumber
    ===================================================== */

    @GetMapping("/{seatId}")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<BaseResponse> getSeatById(
            @PathVariable Long seatId) {

        BaseResponse response =
                adminService.getSeatById(seatId);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }
}
