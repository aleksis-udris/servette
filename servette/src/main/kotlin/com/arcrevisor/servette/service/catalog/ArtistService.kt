package com.arcrevisor.servette.service.catalog

import com.arcrevisor.servette.model.catalog.Artist
import com.arcrevisor.servette.model.catalog.Song
import com.arcrevisor.servette.repository.catalog.ArtistRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class ArtistService(
    private val artistRepository: ArtistRepository,
) {
    fun getSuggestedArtists(): List<Artist> {
        return artistRepository.findAllTop9By()
    }

    fun getArtist(artistId: UUID): Artist {
        val artist =  artistRepository.getArtistByArtistId(artistId)
            ?: throw IllegalArgumentException("Artist with id $artistId not found")

        return artist
    }
}