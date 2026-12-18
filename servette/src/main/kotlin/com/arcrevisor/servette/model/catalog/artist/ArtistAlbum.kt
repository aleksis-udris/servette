package com.arcrevisor.servette.model.catalog.artist

import com.arcrevisor.servette.model.catalog.album.Album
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
    name = "artist_album",
    schema = "music_service",
    indexes = [
        Index(name = "artist_song_song_id_idx", columnList = "song_id", unique = false)
    ]
)
class ArtistAlbum {
    @EmbeddedId
    var id: ArtistAlbumId? = null

    @MapsId("artistId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id")
    var artist: Artist? = null

    @MapsId("albumId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "album_id")
    var album: Album? = null
}


@Embeddable
data class ArtistAlbumId(
    @Column(name = "album_id")
    var albumId: UUID? = null,

    @Column(name = "artist_id")
    var artistId: UUID? = null
) : Serializable