package com.mtb.booking_service.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SeatLockRequestDTO {

    @NotNull
    private Long showtimeId;

    @NotEmpty
    private List<Long> seatIds;
}
