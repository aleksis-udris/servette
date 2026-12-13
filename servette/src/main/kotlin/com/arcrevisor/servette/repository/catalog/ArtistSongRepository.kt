package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.Artist
import com.arcrevisor.servette.model.catalog.ArtistSong
import com.arcrevisor.servette.model.catalog.ArtistSongId
import com.arcrevisor.servette.model.catalog.Song
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface ArtistSongRepository : JpaRepository<ArtistSong, ArtistSongId> {
    @EntityGraph(attributePaths = ["artist"])
    fun findAllBySong(song: Song): List<ArtistSong>

    @EntityGraph(attributePaths = ["song"])
    fun findAllByArtist(artist: Artist): List<ArtistSong>
}