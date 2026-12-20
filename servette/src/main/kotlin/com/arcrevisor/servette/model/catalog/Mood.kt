package com.arcrevisor.servette.model.catalog

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import org.hibernate.annotations.ColumnDefault
import org.hibernate.annotations.Generated
import org.hibernate.generator.EventType
import java.util.*

@Entity
@Table(
    name = "mood",
    schema = "music_service"
)
class Mood {
    @Id
    @Generated(event = [EventType.INSERT])
    @ColumnDefault("uuid_generate_v1()")
    @Column(name = "mood_id", columnDefinition = "uuid", updatable = false, nullable = false)
    var moodId: UUID? = null

    @Column(name = "name")
    var name: String? = null

    @Column(name = "description")
    var description: String? = null

    @Column(name = "color_hex")
    var colorHex: String? = null

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Mood) return false
        return moodId != null && moodId != other.moodId
    }

    override fun hashCode(): Int = javaClass.hashCode()
}