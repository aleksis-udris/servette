package com.arcrevisor.servette.service.catalog.artist

import com.arcrevisor.servette.model.catalog.album.Album
import com.arcrevisor.servette.model.catalog.artist.Artist
import com.arcrevisor.servette.model.catalog.artist.ArtistAlbum
import com.arcrevisor.servette.repository.catalog.artist.ArtistAlbumRepository
import org.springframework.stereotype.Service

@Service
class ArtistAlbumService(
    private val artistAlbumRepository: ArtistAlbumRepository,
) {
    fun getArtistAlbums(artist: Artist): List<ArtistAlbum> {
        return artistAlbumRepository.findAllByArtist(artist)
    }

    fun getAlbumArtists(album: Album): List<ArtistAlbum> {
        return artistAlbumRepository.findAllByAlbum(album)
    }
}