package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.Artist
import com.arcrevisor.servette.model.catalog.Song
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface ArtistRepository : JpaRepository<Artist, UUID> {
    fun findAllTop9By(): List<Artist>

    fun getArtistByArtistId(artistId: UUID): Artist?

    fun findAllByArtistSongsSong(song: Song): List<Artist>
}