package com.arcrevisor.servette.model.catalog.artist

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.Index
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.Generated
import org.hibernate.generator.EventType
import java.time.LocalDateTime
import java.util.UUID

@Entity
@Table(
    name = "artist",
    schema = "music_service",
    indexes = [
        Index(name = "arist_name_idx", columnList = "name", unique = false)
    ]
)
class Artist {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "artist_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var artistId: UUID? = null

    @Column(name= "name")
    var name: String? = null

    @Column(name = "biography")
    var biography: String? = null

    @Column(name = "country")
    var country: String? = null

    @Column(name = "formed_year")
    var formedYear: Int? = null

    @Column(name = "img_bucket")
    var imgBucket: String? = null

    @Column(name = "img_storage_key")
    var imgStorageKey: String? = null

    @Column(name = "verified_at")
    var verifiedAt: LocalDateTime? = LocalDateTime.now()

    @OneToMany(mappedBy = "artist", fetch = FetchType.LAZY)
    var artistSongs: MutableSet<ArtistSong> = mutableSetOf()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Artist) return false
        return artistId != null && artistId == other.artistId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}