package com.mtb.booking_service.service.impl;

import static com.mtb.booking_service.utils.GsUtils.error;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mtb.booking_service.dto.request.ConfirmBookingRequestDTO;
import com.mtb.booking_service.dto.request.SeatLockRequestDTO;
import com.mtb.booking_service.dto.response.AdminSeatDTO;
import com.mtb.booking_service.dto.response.BookingResponseDTO;
import com.mtb.booking_service.dto.response.BookingSeatResponseDTO;

import com.mtb.booking_service.entities.Booking;
import com.mtb.booking_service.entities.BookingSeat;
import com.mtb.booking_service.entities.BookingStatus;
import com.mtb.booking_service.entities.SeatLock;
import com.mtb.booking_service.repository.BookingRepository;
import com.mtb.booking_service.repository.BookingSeatRepository;
import com.mtb.booking_service.repository.SeatLockRepository;

import com.mtb.booking_service.security.JwtUtils;
import com.mtb.booking_service.service.BookingService;

import com.mtb.booking_service.utils.BaseResponse;
import com.mtb.booking_service.utils.ErrorCode;
import com.mtb.booking_service.utils.Errors;
import com.mtb.booking_service.utils.GsUtils;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {

    private static final int LOCK_MINUTES = 5;

    private final SeatLockRepository seatLockRepository;
    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;
    private final JwtUtils jwtUtils;

    private final RestTemplate restTemplate;

    private static final String ADMIN_SEAT_URL =
        "http://localhost:8081/admin/seats/";

    /* =========================================================
       GET REAL SEAT NUMBER FROM ADMIN SERVICE
    ========================================================= */

    private String getRealSeatNumber(Long seatId) {

        try {
            AdminSeatDTO seat =
                restTemplate.getForObject(
                    ADMIN_SEAT_URL + seatId,
                    AdminSeatDTO.class
                );

            return seat != null
                ? seat.getSeatNumber()
                : "S-" + seatId;

        } catch (Exception e) {
            return "S-" + seatId;
        }
    }

    /* ================= LOCK SEATS ================= */

    @Override
    public BaseResponse lockSeats(
        SeatLockRequestDTO dto,
        String authorizationHeader) {

        String jwt = authorizationHeader.substring(7);
        Long userId = jwtUtils.extractUserId(jwt);

        LocalDateTime expiryTime =
            LocalDateTime.now().plusMinutes(LOCK_MINUTES);

        for (Long seatId : dto.getSeatIds()) {

            var existingLock =
                seatLockRepository
                    .findByShowtimeIdAndSeatId(
                        dto.getShowtimeId(), seatId);

            if (existingLock.isPresent() &&
                existingLock.get()
                    .getLockExpiryTime()
                    .isAfter(LocalDateTime.now())) {

                return error(
                    HttpStatus.CONFLICT,
                    ErrorCode.SEAT_ALREADY_LOCKED,
                    Errors.ERROR_TYPE.BOOKING
                );
            }

            seatLockRepository.save(
                SeatLock.builder()
                    .showtimeId(dto.getShowtimeId())
                    .seatId(seatId)
                    .userId(userId)
                    .lockExpiryTime(expiryTime)
                    .build()
            );
        }

        return GsUtils.getBaseResponse(
            HttpStatus.OK,
            "Seats locked successfully"
        );
    }

    /* ================= RELEASE SEATS ================= */

    @Override
    public BaseResponse releaseSeats(
        SeatLockRequestDTO dto,
        String authorizationHeader) {

        String jwt = authorizationHeader.substring(7);
        Long userId = jwtUtils.extractUserId(jwt);

        for (Long seatId : dto.getSeatIds()) {

            seatLockRepository
                .findByShowtimeIdAndSeatId(
                    dto.getShowtimeId(), seatId)
                .ifPresent(lock -> {
                    if (lock.getUserId().equals(userId)) {
                        seatLockRepository.delete(lock);
                    }
                });
        }

        return GsUtils.getBaseResponse(
            HttpStatus.OK,
            "Seats released successfully"
        );
    }

    /* ================= CONFIRM BOOKING (FIXED) ================= */

    @Override
    public BaseResponse confirmBooking(
        ConfirmBookingRequestDTO dto,
        String authorizationHeader) {

        String jwt = authorizationHeader.substring(7);
        Long userId = jwtUtils.extractUserId(jwt);

        // 1. Validate locks
        for (Long seatId : dto.getSeatIds()) {

            var lockOpt =
                seatLockRepository
                    .findByShowtimeIdAndSeatId(
                        dto.getShowtimeId(), seatId);

            if (lockOpt.isEmpty() ||
                !lockOpt.get().getUserId().equals(userId)) {

                return error(
                    HttpStatus.CONFLICT,
                    ErrorCode.SEAT_LOCK_EXPIRED,
                    Errors.ERROR_TYPE.BOOKING
                );
            }
        }

        // 2. Create Booking
        Booking booking = Booking.builder()
            .userId(userId)
            .showtimeId(dto.getShowtimeId())
            .totalAmount(dto.getTotalAmount())
            .status(BookingStatus.CONFIRMED)
            .createdAt(LocalDateTime.now())
            .build();

        bookingRepository.save(booking);

        // 3. Create BookingSeats WITH REAL SEAT NUMBER
        double perSeatPrice =
            dto.getTotalAmount() /
            dto.getSeatIds().size();

        for (Long seatId : dto.getSeatIds()) {

            String seatNumber =
                getRealSeatNumber(seatId);   // ✅ FIX HERE

            BookingSeat bookingSeat =
                BookingSeat.builder()
                    .bookingId(booking.getId())
                    .seatId(seatId)
                    .seatNumber(seatNumber)   // ✅ FIX
                    .price(perSeatPrice)
                    .build();

            bookingSeatRepository.save(bookingSeat);

            seatLockRepository
                .findByShowtimeIdAndSeatId(
                    dto.getShowtimeId(), seatId)
                .ifPresent(seatLockRepository::delete);
        }

        return GsUtils.getBaseResponse(
            HttpStatus.CREATED,
            "Booking confirmed successfully"
        );
    }

    /* ================= GET MY BOOKINGS ================= */

    @Override
    public BaseResponse getMyBookings(
        String authorizationHeader) {

        String jwt = authorizationHeader.substring(7);
        Long userId = jwtUtils.extractUserId(jwt);

        var bookings =
            bookingRepository.findByUserId(userId);

        var response =
            bookings.stream().map(booking -> {

            var seats =
                bookingSeatRepository
                    .findByBookingId(booking.getId())
                    .stream()
                    .map(seat ->
                        BookingSeatResponseDTO.builder()
                            .seatId(seat.getSeatId())
                            .seatNumber(seat.getSeatNumber())
                            .price(seat.getPrice())
                            .build()
                    ).toList();

            return BookingResponseDTO.builder()
                .bookingId(booking.getId())
                .showtimeId(booking.getShowtimeId())
                .totalAmount(booking.getTotalAmount())
                .status(booking.getStatus())
                .createdAt(booking.getCreatedAt())
                .seats(seats)
                .build();

        }).toList();

        return GsUtils.getBaseResponse(
            HttpStatus.OK,
            response
        );
    }

    /* ================= CANCEL BOOKING ================= */

    @Override
    public BaseResponse cancelBooking(
        Long bookingId,
        String authorizationHeader) {

        String jwt = authorizationHeader.substring(7);
        Long userId = jwtUtils.extractUserId(jwt);

        var optionalBooking =
            bookingRepository.findByIdAndUserId(
                bookingId, userId);

        if (optionalBooking.isEmpty()) {
            return error(
                HttpStatus.NOT_FOUND,
                ErrorCode.NO_DATA_FOUND,
                Errors.ERROR_TYPE.BOOKING
            );
        }

        Booking booking = optionalBooking.get();

        if (booking.getStatus() ==
            BookingStatus.CANCELLED) {

            return GsUtils.getBaseResponse(
                HttpStatus.OK,
                "Booking already cancelled"
            );
        }

        booking.setStatus(
            BookingStatus.CANCELLED);

        bookingRepository.save(booking);

        return GsUtils.getBaseResponse(
            HttpStatus.OK,
            "Booking cancelled successfully"
        );
    }
}
