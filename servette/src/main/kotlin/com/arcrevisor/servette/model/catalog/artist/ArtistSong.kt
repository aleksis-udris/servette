package com.arcrevisor.servette.model.catalog.artist

import com.arcrevisor.servette.model.catalog.song.Song
import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import jakarta.persistence.EmbeddedId
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.Index
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MapsId
import jakarta.persistence.Table
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import java.io.Serializable
import java.util.UUID

@Entity
@Table(
    name = "artist_song",
    schema = "music_service",
    indexes = [
        Index(name = "artist_song_song_id_idx", columnList = "song_id", unique = false)
    ]
)
class ArtistSong {
    @EmbeddedId
    var artistSongId: ArtistSongId? = null

    @MapsId("artistId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id")
    var artist: Artist? = null

    @MapsId("songId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id")
    var song: Song? = null

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "artist_type")
    var role: ArtistRole? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ArtistSong) return false
        return artistSongId != null && artistSongId == other.artistSongId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

enum class ArtistRole {
    PRIMARY,
    COLLABORATOR,
    PRODUCER,
    COMPOSER,
    LYRICIST
}

@Embeddable
data class ArtistSongId(
    @Column(name = "song_id")
    var songId: UUID? = null,

    @Column(name = "artist_id")
    var artistId: UUID? = null
) : Serializable