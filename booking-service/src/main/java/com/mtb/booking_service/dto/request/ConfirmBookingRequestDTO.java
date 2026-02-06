package com.mtb.booking_service.dto.request;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConfirmBookingRequestDTO {

    @NotNull
    private Long showtimeId;

    @NotEmpty
    private List<Long> seatIds;

    @NotNull
    private Double totalAmount;
}
