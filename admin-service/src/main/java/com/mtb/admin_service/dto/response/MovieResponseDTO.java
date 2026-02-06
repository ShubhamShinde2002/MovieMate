package com.mtb.admin_service.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieResponseDTO {

    private Long id;
    private String title;
    private String genre;
    private Integer duration;
    private LocalDate releaseDate;
    private String status;
    private String imageUrl;
}
