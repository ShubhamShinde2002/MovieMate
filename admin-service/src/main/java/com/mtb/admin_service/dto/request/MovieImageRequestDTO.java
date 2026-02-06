package com.mtb.admin_service.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieImageRequestDTO {

    @NotNull
    private Long movieId;

    @NotBlank
    private String imageUrl;
}
