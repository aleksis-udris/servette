package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.LyricFormat
import com.arcrevisor.servette.model.catalog.Lyrics
import com.arcrevisor.servette.model.catalog.song.Song
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface LyricsRepository : JpaRepository<Lyrics, UUID> {
    fun findAllBySong(song: Song): List<Lyrics>

    fun getLyricsByLyricsId(lyricsId: UUID): List<Lyrics>

    fun getLyricsBySongAndFormat(song: Song, format: LyricFormat): Lyrics?
}