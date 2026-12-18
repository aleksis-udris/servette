package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.AudioFile
import com.arcrevisor.servette.model.catalog.QualityTier
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

@Repository
interface AudioFileRepository : JpaRepository<AudioFile, UUID> {
    fun getAudioFileBySongSongIdAndQualityTier(songID: UUID, qualityTier: QualityTier): AudioFile?
}