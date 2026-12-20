package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.Genre
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface GenreRepository : JpaRepository<Genre, UUID> {
    fun getGenreByGenreId(genreId: UUID): Genre?
}