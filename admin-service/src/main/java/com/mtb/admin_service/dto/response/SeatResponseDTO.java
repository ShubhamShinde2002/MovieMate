package com.mtb.admin_service.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeatResponseDTO {

    private Long id;
    private Long showtimeId;
    private String seatNumber;
    private String seatType;
    private Boolean isAvailable;
}
