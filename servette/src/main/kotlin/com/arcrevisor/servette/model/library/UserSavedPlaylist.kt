package com.arcrevisor.servette.model.library

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.playlist.Playlist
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
    name = "user_saved_playlist",
    schema = "music_service",
    indexes = [
        Index(name = "user_saved_playlist_playlist_id_idx", columnList = "playlist_id"),
    ]
)
class UserSavedPlaylist {
    @EmbeddedId
    var userPlaylistId: UserPlaylistId? = null

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var playlist: Playlist? = null

    @MapsId("playlistId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "playlist_id")
    var user: User? = null

    @Column(name = "saved_at")
    var savedAt: LocalDateTime? = LocalDateTime.now()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is UserSavedPlaylist) return false
        return userPlaylistId != null && userPlaylistId == other.userPlaylistId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class UserPlaylistId(
    @Column("user_id")
    var userId: UUID? = null,

    @Column("playlist_id")
    var playlistId: UUID? = null
) : Serializable