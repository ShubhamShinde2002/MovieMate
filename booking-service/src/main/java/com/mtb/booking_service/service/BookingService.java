package com.mtb.booking_service.service;
import com.mtb.booking_service.dto.request.ConfirmBookingRequestDTO;
import com.mtb.booking_service.dto.request.SeatLockRequestDTO;
import com.mtb.booking_service.utils.BaseResponse;

public interface BookingService {

    BaseResponse lockSeats(
            SeatLockRequestDTO request,
            String authorizationHeader
    );

    BaseResponse releaseSeats(
            SeatLockRequestDTO request,
            String authorizationHeader
    );
    
    BaseResponse confirmBooking(
            ConfirmBookingRequestDTO request,
            String authorizationHeader
    );
    
    BaseResponse getMyBookings(String authorizationHeader);
    BaseResponse cancelBooking(Long bookingId, String authorizationHeader);

}
