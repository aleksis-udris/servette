package com.arcrevisor.servette.service.user

import com.arcrevisor.servette.dto.user.LoginRequest
import com.arcrevisor.servette.model.user.User
import com.arcrevisor.servette.repository.user.UserRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) {
    fun create(user: User): User = userRepository.save(user)

    fun authenticate(loginRequest: LoginRequest): User {
        val user = userRepository.findByEmailOrUsername(
            loginRequest.identifier,
            loginRequest.identifier
        ) ?: throw IllegalArgumentException("Invalid username/email or password")

        if (!passwordEncoder.matches(loginRequest.password, user.password)) {
            throw IllegalArgumentException("Invalid username/email or password")
        }

        return user
    }

    fun checkEmail(email: String): Boolean = userRepository.existsByEmail(email)

    fun checkUsername(username: String): Boolean = userRepository.existsByUsername(username)
}