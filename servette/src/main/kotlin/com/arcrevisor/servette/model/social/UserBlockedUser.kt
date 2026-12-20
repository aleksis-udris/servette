package com.arcrevisor.servette.model.social

import com.arcrevisor.servette.model.auth.User
import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MapsId
import jakarta.persistence.Table
import java.io.Serializable
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(
    name = "user_blocked_user",
    schema = "music_service",
    indexes = [
        Index(name = "user_block_blocked_user_id_idx", columnList = "blocked_user_id", unique = false),
    ]
)
class UserBlockedUser {
    @EmbeddedId
    var userBlockedUserId: UserBlockedUserId? = null

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null

    @MapsId("blockedUserId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "blocked_user_id")
    var blockedUser: User? = null

    @Column(name = "blocked_at")
    var blockedAt: LocalDateTime? = LocalDateTime.now()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserBlockedUser) return false
        return userBlockedUserId != null && userBlockedUserId == other.userBlockedUserId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class UserBlockedUserId(
    @Column("user_id")
    var userId: UUID? = null,

    @Column("blocked_user_id")
    var blockedUserId: UUID? = null
) : Serializable