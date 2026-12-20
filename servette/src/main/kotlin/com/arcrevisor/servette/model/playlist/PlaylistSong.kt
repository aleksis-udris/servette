package com.arcrevisor.servette.model.playlist

import com.arcrevisor.servette.model.auth.User
import com.arcrevisor.servette.model.catalog.song.Song
import jakarta.persistence.*
import java.io.Serializable
import java.time.LocalDateTime
import java.util.*

@Entity
@Table(
    name = "playlist_song",
    schema = "music_service",
    indexes = [
        Index(name = "unique_playlist_position", columnList = "playlist_id, position", unique = true),
        Index(name = "playlist_song_song_id_idx", columnList = "song_id", unique = true)
    ]
)
class PlaylistSong {
    @EmbeddedId
    var playlistSongId: PlaylistSongId? = null

    @MapsId("playlistId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "playlist_id")
    var playlist: Playlist? = null

    @MapsId("songId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id")
    var song: Song? = null

    @JoinColumn(name = "user_id")
    @ManyToOne(fetch = FetchType.LAZY)
    var user: User? = null

    @Column(name = "position")
    var position: Int = 0

    @Column(name = "added_at")
    var addedAt: LocalDateTime = LocalDateTime.now()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is PlaylistSong) return false
        return playlistSongId != null && playlistSongId == other.playlistSongId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class PlaylistSongId(
    @Column(name = "playlist_id")
    var playlistId: UUID? = null,

    @Column(name = "song_id")
    var songId: UUID? = null
) : Serializable