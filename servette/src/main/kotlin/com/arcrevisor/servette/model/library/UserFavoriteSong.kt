package com.arcrevisor.servette.model.library

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.catalog.song.Song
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
    name = "user_favorite_song",
    schema = "music_service",
    indexes = [
        Index(name = "user_favorite_song_song_id_idx", columnList = "song_id", unique = false),
    ]
)
class UserFavoriteSong {
    @EmbeddedId
    var userSongId: UserSongId? = null

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null

    @MapsId("songId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id")
    var song: Song? = null

    @Column(name = "favorited_at")
    var favoriteAt: LocalDateTime? = LocalDateTime.now()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserFavoriteSong) return false
        return userSongId != null && userSongId == other.userSongId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class UserSongId(
    @Column(name = "user_id")
    var userId: UUID? = null,

    @Column(name = "song_id")
    var songId: UUID? = null
) : Serializable