package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.AudioFile
import com.arcrevisor.servette.model.catalog.QualityTier
import com.arcrevisor.servette.model.catalog.Song
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface AudioFileRepository : JpaRepository<AudioFile, UUID> {
    fun getBySongAndQualityTier(
        song: Song,
        qualityTier: QualityTier = QualityTier.LOSSLESS
    ): AudioFile?

    fun getAudioFileBySongSongIdAndQualityTier(songID: UUID, qualityTier: QualityTier): AudioFile?
}