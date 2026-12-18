package com.arcrevisor.servette.dto.auth

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonProperty

data class LoginRequest (
    @JsonProperty("identifier")
    @JsonAlias("email", "username")
    val identifier: String,

    @JsonProperty("password")
    val password: String
)

data class RegisterRequest (
    @JsonProperty("email") val email: String,
    @JsonProperty("password") val password: String,
    @JsonProperty("username") val username: String,
    @JsonProperty("name") val name: String,
    @JsonProperty("surname") val surname: String,
    @JsonProperty("date_of_birth") val dateOfBirth: String,
    @JsonProperty("country") val country: String
)

data class AuthUser(
    val userId: String,
    val email: String,
    val username: String
)