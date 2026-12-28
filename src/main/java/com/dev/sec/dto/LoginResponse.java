package com.dev.sec.dto;

public record LoginResponse(
    String accessToken,
    String tokenType,
    long expiresIn
) {
}
