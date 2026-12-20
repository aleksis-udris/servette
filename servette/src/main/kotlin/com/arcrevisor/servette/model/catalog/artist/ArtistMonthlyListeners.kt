package com.arcrevisor.servette.model.catalog.artist

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.MapsId
import jakarta.persistence.OneToOne
import jakarta.persistence.Table
import org.hibernate.annotations.Immutable
import java.util.UUID

@Entity
@Table(
    name = "artist_monthly_listeners",
    schema = "music_service"
)
@Immutable
class ArtistMonthlyListeners {
    @Id
    @Column(name = "artist_id")
    var artistId: UUID? = null

    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id", nullable = false)
    var artist: Artist? = null

    @Column(name = "monthly_listeners")
    var monthlyListeners: Long = 0L

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ArtistMonthlyListeners) return false
        return artistId != null && artistId == other.artistId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}