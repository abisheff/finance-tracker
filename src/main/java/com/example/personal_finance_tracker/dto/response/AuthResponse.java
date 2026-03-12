package com.example.personal_finance_tracker.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {
    private String accessToken;
    private String username;
    private String email;
}
