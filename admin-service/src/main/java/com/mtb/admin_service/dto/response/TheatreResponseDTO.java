package com.mtb.admin_service.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TheatreResponseDTO {

    private Long id;
    private String name;
    private String city;
    private String status;
}
