package com.arcrevisor.servette.repository.auth

import com.arcrevisor.servette.model.auth.RefreshToken
import com.arcrevisor.servette.model.user.User
import jakarta.persistence.Id
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface RefreshTokenRepository : JpaRepository<RefreshToken, UUID> {
    fun findByToken(token: String): RefreshToken?
    fun deleteByToken(token: String)
    fun deleteByUserUserId(userId: UUID): Int
}