package com.mtb.booking_service.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import com.mtb.booking_service.entities.BookingStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponseDTO {

    private Long bookingId;
    private Long showtimeId;
    private Double totalAmount;
    private BookingStatus status;
    private LocalDateTime createdAt;
    private List<BookingSeatResponseDTO> seats;
}
