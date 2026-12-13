package com.arcrevisor.servette.repository.catalog

import com.arcrevisor.servette.model.catalog.Album
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional
import java.util.UUID

@Repository
interface AlbumRepository : JpaRepository<Album, UUID> {
    fun findAllByTitleContains(title: String): List<Album>
    fun findAllTop6By(): List<Album>
    fun findAlbumByAlbumId(albumId: UUID): Album?
}