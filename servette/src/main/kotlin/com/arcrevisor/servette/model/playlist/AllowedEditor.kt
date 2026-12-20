package com.arcrevisor.servette.model.playlist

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
    name = "allowed_editor",
    schema = "music_service",
    indexes = [
        Index(name = "allowed_editor_user_id_idx", columnList = "user_id", unique = false)
    ]
)
class AllowedEditor {
    @EmbeddedId
    var playlistUserId: PlaylistUserId? = null

    @MapsId("playlistId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "playlist_id")
    var playlist: Playlist? = null

    @MapsId("userId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null

    @Column(name = "allowed_at", nullable = false)
    var allowedAt: LocalDateTime? = LocalDateTime.now()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is AllowedEditor) return false
        return playlistUserId != null && playlistUserId == other.playlistUserId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class PlaylistUserId(
    @Column(name = "playlist_id")
    var playlistId: UUID? = null,

    @Column(name = "user_id")
    var userId: UUID? = null,
) : Serializable