package com.arcrevisor.servette.model.social

import com.arcrevisor.servette.model.auth.User
import jakarta.persistence.*
import org.hibernate.annotations.Immutable
import java.util.*

@Entity
@Table(
    name = "user_friendship",
    schema = "music_service",
)
@Immutable
class UserFriendship{
    @Id
    @Column(name = "user_id")
    var userId: UUID? = null

    @MapsId
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "friend_id")
    var friend: User? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserFriendship) return false
        return userId == other.userId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}