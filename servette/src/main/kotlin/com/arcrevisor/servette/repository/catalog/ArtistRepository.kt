package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.artist.Artist
import com.arcrevisor.servette.model.catalog.song.Song
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface ArtistRepository : JpaRepository<Artist, UUID> {
    fun findTop9By(): List<Artist>

    fun getArtistByArtistId(artistId: UUID): Artist?

    fun findAllByArtistSongsSong(song: Song): List<Artist>
}