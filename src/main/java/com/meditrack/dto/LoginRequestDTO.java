package com.meditrack.dto;

import lombok.Data;

@Data
public class LoginRequestDTO {
    private String login; // supports both username or email
    private String password;
}
