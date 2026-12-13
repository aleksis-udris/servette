package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.Album
import com.arcrevisor.servette.model.catalog.Artist
import com.arcrevisor.servette.model.catalog.ArtistAlbum
import com.arcrevisor.servette.model.catalog.ArtistAlbumId
import com.arcrevisor.servette.model.catalog.ArtistSong
import com.arcrevisor.servette.model.catalog.ArtistSongId
import com.arcrevisor.servette.model.catalog.Song
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface ArtistAlbumRepository : JpaRepository<ArtistAlbum, ArtistAlbumId> {
    @EntityGraph(attributePaths = ["artist"])
    fun findAllByAlbum(album: Album): List<ArtistAlbum>

    @EntityGraph(attributePaths = ["album"])
    fun findAllByArtist(artist: Artist): List<ArtistAlbum>
}