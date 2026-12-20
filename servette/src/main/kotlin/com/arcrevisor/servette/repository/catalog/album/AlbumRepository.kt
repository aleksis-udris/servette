package com.arcrevisor.servette.repository.catalog.album

import com.arcrevisor.servette.model.catalog.album.Album
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface AlbumRepository : JpaRepository<Album, UUID> {
    fun findAllByTitleContainsIgnoreCase(title: String): List<Album>
    fun findTop6By(): List<Album>
    fun findAlbumByAlbumId(albumId: UUID): Album?
}