package com.arcrevisor.servette.model.social

import com.arcrevisor.servette.model.auth.User
import jakarta.persistence.*
import org.hibernate.annotations.Immutable
import java.io.Serializable
import java.util.*

@Entity
@Immutable
@Table(
    name = "user_friendship",
    schema = "music_service",
)
class UserFriendship{
    @EmbeddedId
    var userFriendId: UserFriendId? = null

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null

    @MapsId("friendId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "friend_id")
    var friend: User? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserFriendship) return false
        return userFriendId != null && userFriendId == other.userFriendId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class UserFriendId(
    @Column(name = "user_id")
    var userId: UUID? = null,

    @Column(name = "friend_id")
    var friendId: UUID? = null
) : Serializable