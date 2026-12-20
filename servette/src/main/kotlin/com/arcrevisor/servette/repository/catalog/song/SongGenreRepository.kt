package com.arcrevisor.servette.repository.catalog.song

import com.arcrevisor.servette.model.catalog.Genre
import com.arcrevisor.servette.model.catalog.song.Song
import com.arcrevisor.servette.model.catalog.song.SongGenre
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface SongGenreRepository : JpaRepository<SongGenre, UUID> {
    @EntityGraph(attributePaths = ["genre"])
    fun findAllBySong(song: Song): List<SongGenre>

    @EntityGraph(attributePaths = ["song"])
    fun findAllByGenre(genre: Genre): List<SongGenre>
}