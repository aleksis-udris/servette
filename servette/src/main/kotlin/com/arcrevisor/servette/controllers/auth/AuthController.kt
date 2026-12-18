package com.arcrevisor.servette.controllers.auth

import com.arcrevisor.servette.config.SecurityConfig
import com.arcrevisor.servette.dto.auth.AuthResponse
import com.arcrevisor.servette.dto.auth.RefreshTokenRequest
import com.arcrevisor.servette.dto.auth.LoginRequest
import com.arcrevisor.servette.dto.auth.RegisterRequest
import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.service.auth.JwtService
import com.arcrevisor.servette.service.auth.UserService
import jakarta.transaction.Transactional
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDate

@RestController
@RequestMapping("/api/auth")
class AuthController(
    val userService: UserService,
    val jwtService: JwtService,
    val securityConfig: SecurityConfig
) {
    @PostMapping("/register")
    fun register(
            @RequestBody registerRequest: RegisterRequest
    ): ResponseEntity<AuthResponse> {
        val user = User()
        user.email = registerRequest.email
        user.username = registerRequest.username
        user.password = securityConfig.passwordEncoder().encode(registerRequest.password).toString()
        user.name = registerRequest.name
        user.surname = registerRequest.surname
        user.dateOfBirth = LocalDate.parse(registerRequest.dateOfBirth)
        user.country = registerRequest.country

        val createdUser = this.userService.create(user)

        return ResponseEntity.ok(jwtService.issueTokens(createdUser))
    }

    @PostMapping("/login")
    fun login(@RequestBody loginRequest: LoginRequest): ResponseEntity<AuthResponse> {
        val user = userService.authenticate(loginRequest)

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(jwtService.issueTokens(user))
    }

    @PostMapping("/logout")
    fun logout(@RequestBody request: RefreshTokenRequest): ResponseEntity<Void> {
        jwtService.revokeRefreshToken(request.refreshToken)

        return ResponseEntity.noContent().build()
    }

    @PostMapping("/refresh")
    @Transactional
    fun refresh(@RequestBody request: RefreshTokenRequest): ResponseEntity<AuthResponse> {
        val response = jwtService.rotateRefreshToken(request.refreshToken)
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        return ResponseEntity.ok(response)
    }

    @GetMapping("/check/email/{email}")
    fun checkEmail(@PathVariable email: String): ResponseEntity<Boolean> {
        val response = userService.checkEmail(email)

        return ResponseEntity.ok(response)
    }

    @GetMapping("/check/username/{username}")
    fun checkUsername(@PathVariable username: String): ResponseEntity<Boolean> {
        val response = userService.checkUsername(username)

        return ResponseEntity.ok(response)
    }
}