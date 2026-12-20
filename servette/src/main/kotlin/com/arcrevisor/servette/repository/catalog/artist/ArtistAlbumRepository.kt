package com.arcrevisor.servette.repository.catalog.artist

import com.arcrevisor.servette.model.catalog.album.Album
import com.arcrevisor.servette.model.catalog.artist.Artist
import com.arcrevisor.servette.model.catalog.artist.ArtistAlbum
import com.arcrevisor.servette.model.catalog.artist.ArtistAlbumId
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ArtistAlbumRepository : JpaRepository<ArtistAlbum, ArtistAlbumId> {
    @EntityGraph(attributePaths = ["artist"])
    fun findAllByAlbum(album: Album): List<ArtistAlbum>

    @EntityGraph(attributePaths = ["album"])
    fun findAllByArtist(artist: Artist): List<ArtistAlbum>
}