package com.arcrevisor.servette.service.catalog.song

import com.arcrevisor.servette.model.catalog.album.Album
import com.arcrevisor.servette.model.catalog.artist.Artist
import com.arcrevisor.servette.model.catalog.song.Song
import com.arcrevisor.servette.repository.catalog.song.SongRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class SongService(
    private val songRepository: SongRepository
) {
    fun getSuggestedSongs(): List<Song> {
        return songRepository.findTop16By()
    }

    fun getAlbumSongs(album: Album): List<Song> {
        return songRepository.findAllByAlbum(album)
    }

    fun getArtistSongs(artist: Artist): List<Song> {
        return songRepository.findTop5ByArtistSongsArtistOrderByStatsTotalPlaysDesc(artist)
    }

    fun getSong(songId: UUID): Song {
        return songRepository.findSongBySongId(songId)
            ?: throw IllegalArgumentException("Song with id $songId not found")
    }
}