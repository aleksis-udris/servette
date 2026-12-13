package com.arcrevisor.servette.service.catalog

import com.arcrevisor.servette.model.catalog.Artist
import com.arcrevisor.servette.model.catalog.ArtistSong
import com.arcrevisor.servette.model.catalog.Song
import com.arcrevisor.servette.repository.catalog.ArtistSongRepository
import org.springframework.stereotype.Service

@Service
class ArtistSongService(
    private val artistSongRepository: ArtistSongRepository,
) {
    fun getArtistSongs(artist: Artist): List<ArtistSong> {
        return artistSongRepository.findAllByArtist(artist)
    }

    fun getSongArtists(song: Song): List<ArtistSong> {
        return artistSongRepository.findAllBySong(song)
    }
}