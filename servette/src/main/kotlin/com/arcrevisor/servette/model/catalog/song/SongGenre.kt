package com.arcrevisor.servette.model.catalog.song

import com.arcrevisor.servette.model.catalog.Genre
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
import java.util.UUID

@Entity
@Table(
    name = "song_genre",
    schema = "music_service",
    indexes = [
        Index(name = "song_genre_song_id_idx", columnList = "category_id", unique = false)
    ]
)
class SongGenre {
    @EmbeddedId
    var songGenreId: SongGenreId? = null

    @MapsId("genreId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "genre_id")
    var genre: Genre? = null

    @MapsId("songId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id")
    var song: Song? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is SongGenre) return false
        return songGenreId != null && songGenreId == other.songGenreId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}

@Embeddable
data class SongGenreId(
    @Column(name = "genre_id")
    var genreId: UUID? = null,

    @Column(name = "song_id")
    var songId: UUID? = null
) : Serializable