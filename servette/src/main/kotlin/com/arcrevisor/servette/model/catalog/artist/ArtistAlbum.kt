package com.arcrevisor.servette.model.catalog.artist

import com.arcrevisor.servette.model.catalog.album.Album
import jakarta.persistence.*
import java.io.Serializable
import java.util.*

@Entity
@Table(
    name = "artist_album",
    schema = "music_service",
    indexes = [
        Index(name = "artist_album_album_id_idx", columnList = "song_id", unique = false)
    ]
)
class ArtistAlbum {
    @EmbeddedId
    var artistAlbumId: ArtistAlbumId? = null

    @MapsId("artistId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id")
    var artist: Artist? = null

    @MapsId("albumId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id")
    var album: Album? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ArtistAlbum) return false
        return artistAlbumId != null && artistAlbumId == other.artistAlbumId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}


@Embeddable
data class ArtistAlbumId(
    @Column(name = "album_id")
    var albumId: UUID? = null,

    @Column(name = "artist_id")
    var artistId: UUID? = null
) : Serializable