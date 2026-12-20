package com.arcrevisor.servette.repository.catalog.artist

import com.arcrevisor.servette.model.catalog.artist.Artist
import com.arcrevisor.servette.model.catalog.song.Song
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface ArtistRepository : JpaRepository<Artist, UUID> {
    fun findAllByNameContainingIgnoreCase(name: String): List<Artist>

    fun findTop9By(): List<Artist>

    fun getArtistByArtistId(artistId: UUID): Artist?

    fun findAllByArtistSongsSong(song: Song): List<Artist>
}