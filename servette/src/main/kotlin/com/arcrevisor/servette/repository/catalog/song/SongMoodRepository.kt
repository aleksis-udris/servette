package com.arcrevisor.servette.repository.catalog.song

import com.arcrevisor.servette.model.catalog.Mood
import com.arcrevisor.servette.model.catalog.song.Song
import com.arcrevisor.servette.model.catalog.song.SongMood
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface SongMoodRepository : JpaRepository<SongMood, UUID> {
    @EntityGraph(attributePaths = ["mood"])
    fun findAllBySong(song: Song): List<SongMood>

    @EntityGraph(attributePaths = ["song"])
    fun findAllByMood(mood: Mood): List<SongMood>
}