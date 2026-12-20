package com.arcrevisor.servette.repository.catalog.artist

import com.arcrevisor.servette.model.catalog.artist.Artist
import com.arcrevisor.servette.model.catalog.artist.ArtistSong
import com.arcrevisor.servette.model.catalog.artist.ArtistSongId
import com.arcrevisor.servette.model.catalog.song.Song
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ArtistSongRepository : JpaRepository<ArtistSong, ArtistSongId> {
    @EntityGraph(attributePaths = ["artist"])
    fun findAllBySong(song: Song): List<ArtistSong>

    @EntityGraph(attributePaths = ["song"])
    fun findAllByArtist(artist: Artist): List<ArtistSong>
}