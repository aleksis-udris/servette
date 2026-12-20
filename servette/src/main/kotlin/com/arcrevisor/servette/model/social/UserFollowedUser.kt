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
    name = "user_followed_user",
    schema = "music_service",
    indexes = [
        Index(name = "user_followed_user_followed_user_Id_idx", columnList = "followed_user_id")
    ]
)
class UserFollowedUser {
    @EmbeddedId
    var userFollowedUserId: UserFollowedUserId? = null

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null

    @MapsId("followedUserId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "followed_user_id")
    var followedUser: User? = null

    @Column(name = "followed_at")
    var followedAt: LocalDateTime? = LocalDateTime.now()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserFollowedUser) return false
        return userFollowedUserId != null && userFollowedUserId == other.userFollowedUserId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class UserFollowedUserId(
    @Column(name = "user_id")
    var userId: UUID? = null,

    @Column(name = "followed_user_id")
    var followedUserId: UUID? = null
) : Serializable