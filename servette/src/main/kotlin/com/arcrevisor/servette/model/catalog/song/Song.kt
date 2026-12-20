package com.arcrevisor.servette.model.catalog.song

import com.arcrevisor.servette.model.catalog.album.Album
import com.arcrevisor.servette.model.catalog.AudioFile
import com.arcrevisor.servette.model.catalog.artist.ArtistSong
import com.arcrevisor.servette.model.playlist.PlaylistSong
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToMany
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.Generated
import org.hibernate.generator.EventType
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(
    name = "\"song\"",
    schema = "music_service",
    indexes = [
        Index(name = "song_title_idx", columnList = "title", unique = false)
    ]
)
class Song {

    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "song_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var songId: UUID? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id")
    var album: Album? = null

    @Column(name = "title")
    var title: String? = null

    @Column(name = "duration_ms")
    var durationMs: Int? = null

    @Column(name = "track_num")
    var trackNum: Int? = null

    @Column(name = "explicit")
    var explicit: Boolean? = null

    @Column(name = "isrc")
    var isrc: String? = null

    @Column(name = "language")
    var language: String? = null

    @Column(name = "bpm")
    var bpm: Int? = null

    @Column(name = "key_signature")
    var keySignature: String? = null

    @Column(name = "created_at")
    var createdAt: LocalDateTime? = null

    @OneToMany(mappedBy = "song", fetch = FetchType.LAZY)
    val artistSongs: MutableSet<ArtistSong> = mutableSetOf()

    @OneToMany(mappedBy = "song", fetch = FetchType.LAZY)
    val audioFiles: MutableSet<AudioFile> = mutableSetOf()

    @OneToMany(mappedBy = "song", fetch = FetchType.LAZY)
    var playlistSongs: MutableList<PlaylistSong> = mutableListOf()

    @OneToOne(mappedBy = "song")
    var stats: SongStats? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Song) return false
        return songId != null && songId == other.songId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}