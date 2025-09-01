package com.meditrack.dto;

import lombok.Builder;
import lombok.Data;
@Builder
@Data
public class AppUserDTO {
    private Long id;

    private String username;
    private String email;
}
