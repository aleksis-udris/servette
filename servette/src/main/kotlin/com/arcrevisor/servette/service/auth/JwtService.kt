package com.arcrevisor.servette.service.auth

import com.arcrevisor.servette.config.JwtProperties
import com.arcrevisor.servette.dto.auth.AuthResponse
import com.arcrevisor.servette.model.auth.RefreshToken
import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.repository.auth.RefreshTokenRepository
import com.arcrevisor.servette.repository.auth.UserRepository
import com.auth0.jwt.JWT
import com.auth0.jwt.JWTVerifier
import com.auth0.jwt.algorithms.Algorithm
import com.auth0.jwt.interfaces.DecodedJWT
import jakarta.transaction.Transactional
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import java.security.MessageDigest
import java.security.SecureRandom
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.time.temporal.ChronoUnit
import java.util.Base64
import java.util.UUID

@Service
class JwtService(
    private val jwtProperties: JwtProperties,
    private val refreshTokenRepository: RefreshTokenRepository,
    private val userRepository: UserRepository
) {
    data class IssuedRefreshToken(
        val rawToken: String,
        val entity: RefreshToken
    )

    private val algorithm: Algorithm = Algorithm
        .HMAC256(jwtProperties.secret)

    private val verifier: JWTVerifier = JWT.require(algorithm)
        .withIssuer("servette-api")
        .build()

    private val secureRandom = SecureRandom()

    private fun generateSecureToken(): String {
        val bytes = ByteArray(32)
        secureRandom.nextBytes(bytes)
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes)
    }

    @OptIn(ExperimentalStdlibApi::class)
    private fun hashToken(rawToken: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(rawToken.toByteArray(Charsets.UTF_8))
        return hashBytes.toHexString()
    }

    fun generateAccessToken(userId: UUID): String {
        val now = Instant.now()
        val user = userRepository.findByIdOrNull(userId) ?: throw IllegalArgumentException("User with id $userId not found")

        return JWT.create()
            .withIssuer("servette-api")
            .withSubject(user.userId.toString())
            .withClaim("email", user.email)
            .withClaim("username", user.username)
            .withIssuedAt(now)
            .withExpiresAt(now.plusMillis(jwtProperties.accessTokenExpiration))
            .sign(algorithm)
    }

    @Transactional
    fun createRefreshToken(user: User): IssuedRefreshToken {
        val rawToken = generateSecureToken()
        val tokenHash = hashToken(rawToken)
        val expiresAt = LocalDateTime.now(ZoneOffset.UTC)
            .plus(jwtProperties.refreshTokenExpiration, ChronoUnit.MILLIS)

        val refreshToken = RefreshToken()

        refreshToken.token = tokenHash
        refreshToken.user = user
        refreshToken.expiresAt = expiresAt

        val entity = refreshTokenRepository.save(refreshToken)
        return IssuedRefreshToken(rawToken = rawToken, entity = entity)
    }

    fun findValidRefreshToken(rawToken: String): RefreshToken? {
        val tokenHash = hashToken(rawToken)
        val stored = refreshTokenRepository.findByToken(tokenHash) ?: return null

        if (stored.expiresAt.isBefore(LocalDateTime.now(ZoneOffset.UTC))) {
            refreshTokenRepository.delete(stored)
            return null
        }
        return stored
    }

    fun validateAndDecodeToken(token: String): DecodedJWT {
        return verifier.verify(token)
    }

    @Transactional
    fun issueTokens(user: User): AuthResponse {
        val accessToken = generateAccessToken(user.userId!!)
        val issuedRefresh = createRefreshToken(user)
        return AuthResponse(
            accessToken = accessToken,
            refreshToken = issuedRefresh.rawToken,
            expiresInMs = jwtProperties.accessTokenExpiration
        )
    }

    @Transactional
    fun rotateRefreshToken(rawRefreshToken: String): AuthResponse? {
        val storedToken = findValidRefreshToken(rawRefreshToken) ?: return null
        val user = storedToken.user
            ?: throw IllegalStateException("User ${storedToken.user?.userId} not found")

        val graceEnd = LocalDateTime.now(ZoneOffset.UTC).plusSeconds(60)
        if (storedToken.expiresAt.isAfter(graceEnd)) storedToken.expiresAt = graceEnd

        return issueTokens(user)
    }

    @Transactional
    fun revokeRefreshToken(rawRefreshToken: String) {
        val tokenHash = hashToken(rawRefreshToken)
        refreshTokenRepository.deleteByToken(tokenHash)
    }
}