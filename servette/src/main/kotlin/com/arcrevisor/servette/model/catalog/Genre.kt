package com.arcrevisor.servette.model.catalog

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.Generated
import org.hibernate.generator.EventType
import java.util.*

@Entity
@Table(
    name = "genre",
    schema = "music_service",
)
class Genre {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "genre_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var genreId: UUID? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_genre_id")
    var parentGenre: Genre? = null

    @Column(name = "name")
    var name: String? = null

    @Column(name = "description")
    var description: String? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Genre) return false
        return genreId != null && genreId == other.genreId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}