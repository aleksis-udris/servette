package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.Mood
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface MoodRepository : JpaRepository<Mood, UUID> {
    fun getMoodByMoodId(moodId: UUID): Mood?
}