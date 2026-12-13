package com.arcrevisor.servette.service.catalog

import com.arcrevisor.servette.model.catalog.AudioFile
import com.arcrevisor.servette.model.catalog.QualityTier
import com.arcrevisor.servette.model.catalog.Song
import com.arcrevisor.servette.repository.catalog.AudioFileRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class AudioFileService(
    private val audioFileRepository: AudioFileRepository
) {
    fun getFileBySong(songId: UUID, qualityTier: QualityTier): AudioFile {
        val audioFile = audioFileRepository.getAudioFileBySongSongIdAndQualityTier(
            songID = songId,
            qualityTier = qualityTier
        ) ?: throw IllegalArgumentException("No such audio file found for id $songId")

        return audioFile
    }
}