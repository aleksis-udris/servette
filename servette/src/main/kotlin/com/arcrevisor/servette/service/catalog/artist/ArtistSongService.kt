package com.arcrevisor.servette.service.catalog.artist

import com.arcrevisor.servette.model.catalog.artist.ArtistSong
import com.arcrevisor.servette.model.catalog.song.Song
import com.arcrevisor.servette.repository.catalog.artist.ArtistSongRepository
import org.springframework.stereotype.Service

@Service
class ArtistSongService(
    private val artistSongRepository: ArtistSongRepository,
) {
    fun getSongArtists(song: Song): List<ArtistSong> {
        return artistSongRepository.findAllBySong(song)
    }
}