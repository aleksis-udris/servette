package com.arcrevisor.servette.service.catalog.artist

import com.arcrevisor.servette.model.catalog.artist.Artist
import com.arcrevisor.servette.repository.catalog.artist.ArtistRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class ArtistService(
    private val artistRepository: ArtistRepository,
) {
    fun getSuggestedArtists(): List<Artist> {
        return artistRepository.findTop9By()
    }

    fun getArtist(artistId: UUID): Artist {
        val artist =  artistRepository.getArtistByArtistId(artistId)
            ?: throw IllegalArgumentException("Artist with id $artistId not found")

        return artist
    }
}