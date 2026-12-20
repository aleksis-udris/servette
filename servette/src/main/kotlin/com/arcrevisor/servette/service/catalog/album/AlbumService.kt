package com.arcrevisor.servette.service.catalog.album

import com.arcrevisor.servette.model.catalog.album.Album
import com.arcrevisor.servette.repository.catalog.album.AlbumRepository
import org.springframework.stereotype.Service
import java.util.UUID

@Service
class AlbumService(
    private val albumRepository: AlbumRepository
) {
    fun getAlbum(albumId: UUID): Album {
        val album = albumRepository.findAlbumByAlbumId(albumId)
            ?: throw IllegalArgumentException("Album with id $albumId does not exist")

        return album
    }

    fun getSuggestedAlbums(): List<Album> {
        return albumRepository.findTop6By()
    }
}