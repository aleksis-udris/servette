package com.arcrevisor.servette.model.library

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.catalog.artist.Artist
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
    name = "user_followed_artist",
    schema = "music_service",
    indexes = [
        Index(name = "user_followed_artist_artist_id_idx", columnList = "artist_id", unique = false)
    ]
)
class UserFollowedArtist {
    @EmbeddedId
    var userFollowedArtistId: UserFollowedArtistId? = null

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null

    @MapsId("artistId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id")
    var artist: Artist? = null

    @Column(name = "followed_at")
    var followedAt: LocalDateTime? = LocalDateTime.now()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserFollowedArtist) return false
        return userFollowedArtistId != null && userFollowedArtistId == other.userFollowedArtistId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class UserFollowedArtistId(
    @Column(name = "user_id")
    var userId: UUID? = null,

    @Column(name = "artist_id")
    var artistId: UUID? = null
) : Serializable