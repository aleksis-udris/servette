package com.arcrevisor.servette.controllers

import com.arcrevisor.servette.config.StorageProperties
import com.arcrevisor.servette.config.StreamProperties
import com.arcrevisor.servette.model.catalog.QualityTier
import com.arcrevisor.servette.repository.catalog.AlbumRepository
import com.arcrevisor.servette.service.catalog.AlbumService
import com.arcrevisor.servette.service.catalog.ArtistService
import com.arcrevisor.servette.service.catalog.AudioFileService
import com.arcrevisor.servette.service.catalog.SongService
import org.springframework.core.io.FileSystemResource
import org.springframework.core.io.Resource
import org.springframework.core.io.support.ResourceRegion
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpRange
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.MediaTypeFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.nio.file.Files
import java.nio.file.Paths
import java.util.UUID
import kotlin.io.path.Path
import kotlin.io.path.absolutePathString
import kotlin.io.path.exists
import kotlin.io.path.isRegularFile
import kotlin.math.min

@RestController
@RequestMapping("/api/files")
class FileStreamController(
    private val streamProperties: StreamProperties,
    private val albumService: AlbumService,
    private val artistService: ArtistService,
    private val storageProperties: StorageProperties,
    private val audioFileService: AudioFileService,
    private val songService: SongService
) {

    val startPath = Path(storageProperties.storageDirectory)

    @GetMapping("/stream/song/{quality}/{songId}")
    fun getSongStream(
        @PathVariable songId: String,
        @PathVariable quality: String
    ): ResponseEntity<Resource> {
        val file = audioFileService.getFileBySong(UUID.fromString(songId), QualityTier.valueOf(quality))

        val filePath = startPath
            .resolve(requireNotNull(file.bucket).trim('/', '\\'))
            .resolve(requireNotNull(file.storageKey).trimStart('/', '\\'))
            .normalize()

        if (!filePath.exists() || !filePath.isRegularFile()) {
            println("File not found: $filePath")
            return ResponseEntity.notFound().build()
        }

        val songResource: Resource = FileSystemResource(filePath)

        val mediaType = when (val formatString = requireNotNull(file.format.toString()).lowercase()) {
            "mp3" -> "audio/mpeg"
            "m4a" -> "audio/mp4"
            else -> "audio/$formatString"
        }

        return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(mediaType))
            .header(HttpHeaders.CONTENT_DISPOSITION, "inline")
            .body(songResource)
    }

    @GetMapping("/pictures/artist/{artistId}")
    fun getArtistPicture(
        @PathVariable artistId: String,
    ): ResponseEntity<Resource> {
        val artist = artistService.getArtist(UUID.fromString(artistId))

        val filePath = startPath
            .resolve(requireNotNull(artist.imgBucket).trim('/', '\\'))
            .resolve(requireNotNull(artist.imgStorageKey).trimStart('/', '\\'))
            .normalize()

        print("Artist path: ${filePath.absolutePathString()}")

        if (!filePath.exists() || !filePath.isRegularFile()) {
            return ResponseEntity.notFound().build()
        }

        val resource: Resource = FileSystemResource(filePath)

        val detectedType = Files.probeContentType(filePath)
            ?: MediaTypeFactory.getMediaType(resource).map { it.toString() }.orElse("image/jpeg")

        return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(detectedType))
            .body(resource)
    }

    @GetMapping("/covers/album/{albumId}")
    fun getAlbumCover(
        @PathVariable albumId: String
    ) : ResponseEntity<Resource> {
        val album = albumService.getAlbum(UUID.fromString(albumId))

        val filePath = startPath
            .resolve(requireNotNull(album.imgBucket).trim('/', '\\'))
            .resolve(requireNotNull(album.imgStorageKey).trimStart('/', '\\'))
            .normalize()

        if (!filePath.exists() || !filePath.isRegularFile()) {
            return ResponseEntity.notFound().build()
        }

        val resource: Resource = FileSystemResource(filePath)

        val detectedType = Files.probeContentType(filePath)
            ?: MediaTypeFactory.getMediaType(resource).map { it.toString() }
                .orElse("image/jpeg")

        return ResponseEntity.ok()
            .contentType(MediaType.parseMediaType(detectedType))
            .body(resource)
    }

    private fun buildResourceRegion(
        resource: Resource,
        headers: HttpHeaders,
        contentLength: Long
    ): ResourceRegion {
        val range = headers.range.firstOrNull()

        return if (range != null) {
            val start = range.getRangeStart(contentLength)
            val end = range.getRangeEnd(contentLength)
            val rangeLength = min(streamProperties.chunkSize, end - start + 1)
            ResourceRegion(resource, start, rangeLength)
        } else {
            val rangeLength = min(streamProperties.chunkSize, contentLength)
            ResourceRegion(resource, 0, rangeLength)
        }
    }
}