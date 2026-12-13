package com.arcrevisor.servette.model.auth

import com.arcrevisor.servette.model.user.User
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MapsId
import jakarta.persistence.Table
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.Generated
import org.hibernate.generator.EventType
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(
    name = "refresh_token",
    schema = "music_service",
    indexes = [
        Index(name = "idx_refresh_token_user_id", columnList = "user_id", unique = false)
    ]
)
class RefreshToken {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "token_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var tokenId: UUID? = null

    @Column(nullable = false, unique = true)
    var token: String = ""

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="user_id")
    var user: User? = null

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    var createdAt: LocalDateTime = LocalDateTime.now()

    @Column(name = "expires_at", nullable = false, updatable = false)
    var expiresAt: LocalDateTime = LocalDateTime.now()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is RefreshToken) return false
        return tokenId != null && tokenId == other.tokenId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}