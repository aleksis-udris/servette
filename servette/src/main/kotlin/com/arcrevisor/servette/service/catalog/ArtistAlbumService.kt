package com.arcrevisor.servette.service.catalog

import com.arcrevisor.servette.model.catalog.Album
import com.arcrevisor.servette.model.catalog.Artist
import com.arcrevisor.servette.model.catalog.ArtistAlbum
import com.arcrevisor.servette.model.catalog.ArtistSong
import com.arcrevisor.servette.model.catalog.Song
import com.arcrevisor.servette.repository.catalog.ArtistAlbumRepository
import com.arcrevisor.servette.repository.catalog.ArtistSongRepository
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