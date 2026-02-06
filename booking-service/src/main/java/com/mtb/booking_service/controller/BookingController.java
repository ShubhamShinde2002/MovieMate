package com.mtb.booking_service.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mtb.booking_service.dto.request.ConfirmBookingRequestDTO;
import com.mtb.booking_service.dto.request.SeatLockRequestDTO;
import com.mtb.booking_service.entities.SeatLock;
import com.mtb.booking_service.repository.SeatLockRepository;
import com.mtb.booking_service.service.BookingService;
import com.mtb.booking_service.utils.BaseResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
@PreAuthorize("hasRole('CUSTOMER')")
public class BookingController {

    private final BookingService bookingService;
private final SeatLockRepository seatLockRepository;
    /* ===================== LOCK SEATS ===================== */

    @PostMapping("/lock-seats")
    public ResponseEntity<BaseResponse> lockSeats(
            @RequestHeader("Authorization") String authorization,
            @RequestBody @Valid SeatLockRequestDTO request) {

        BaseResponse response =
                bookingService.lockSeats(request, authorization);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    /* ===================== RELEASE SEATS ===================== */

    @PostMapping("/release-seats")
    public ResponseEntity<BaseResponse> releaseSeats(
            @RequestHeader("Authorization") String authorization,
            @RequestBody @Valid SeatLockRequestDTO request) {

        BaseResponse response =
                bookingService.releaseSeats(request, authorization);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    /* ===================== CONFIRM BOOKING ===================== */

    @PostMapping("/confirm")
    public ResponseEntity<BaseResponse> confirmBooking(
            @RequestHeader("Authorization") String authorization,
            @RequestBody @Valid ConfirmBookingRequestDTO request) {

        BaseResponse response =
                bookingService.confirmBooking(request, authorization);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    /* ===================== GET MY BOOKINGS ===================== */

    @GetMapping("/my")
    public ResponseEntity<BaseResponse> getMyBookings(
            @RequestHeader("Authorization") String authorization) {

        BaseResponse response =
                bookingService.getMyBookings(authorization);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    /* ===================== CANCEL BOOKING ===================== */

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<BaseResponse> cancelBooking(
            @PathVariable Long bookingId,
            @RequestHeader("Authorization") String authorization) {

        BaseResponse response =
                bookingService.cancelBooking(bookingId, authorization);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }
    @GetMapping("/locked/{showtimeId}")
    public ResponseEntity<List<Long>> getLockedSeats(
        @PathVariable Long showtimeId) {

      List<Long> locked =
         seatLockRepository
            .findAllByShowtimeId(showtimeId)
            .stream()
            .filter(l ->
               l.getLockExpiryTime()
                .isAfter(LocalDateTime.now()))
            .map(SeatLock::getSeatId)
            .toList();

      return ResponseEntity.ok(locked);
    }

}
