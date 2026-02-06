package com.mtb.booking_service.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AdminSeatDTO {

    private Long id;
    private String seatNumber;
    private Boolean isAvailable;
}
