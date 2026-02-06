package com.mtb.admin_service.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MovieImageResponseDTO {

    private Long id;
    private Long movieId;
    private String imageUrl;
}
