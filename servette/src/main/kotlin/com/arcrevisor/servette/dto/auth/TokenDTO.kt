package com.arcrevisor.servette.dto.auth

import com.fasterxml.jackson.annotation.JsonProperty

data class AuthResponse(
    @JsonProperty("access_token") val accessToken: String,
    @JsonProperty("refresh_token") val refreshToken: String,
    @JsonProperty("expires_in_ms") val expiresInMs: Long
)

data class RefreshTokenRequest(
    @JsonProperty("refresh_token") val refreshToken: String
)