package com.mtb.admin_service.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShowtimeResponseDTO {

    private Long id;
    private Long movieId;
    private Long theatreId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Double price;
}
