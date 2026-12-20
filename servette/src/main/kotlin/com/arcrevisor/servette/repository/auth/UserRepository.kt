package com.arcrevisor.servette.repository.auth

import com.arcrevisor.servette.model.auth.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface UserRepository : JpaRepository<User, UUID> {
    fun findAllByUsernameContainingIgnoreCase(username: String): List<User>
    fun findByEmailOrUsername(email: String, username: String): User?
    fun existsByEmail(email: String): Boolean
    fun existsByUsername(username: String): Boolean
}