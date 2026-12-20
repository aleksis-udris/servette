package com.arcrevisor.servette.repository.catalog.artist

import com.arcrevisor.servette.model.catalog.artist.Artist
import com.arcrevisor.servette.model.catalog.artist.ArtistMonthlyListeners
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface ArtistMonthlyListenersRepository : JpaRepository<ArtistMonthlyListeners, UUID> {
    fun findTop1ArtistMonthlyListenersByArtist(artist: Artist): List<ArtistMonthlyListeners>
}