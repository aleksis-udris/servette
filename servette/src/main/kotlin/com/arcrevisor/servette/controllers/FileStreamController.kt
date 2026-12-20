package com.arcrevisor.servette.controllers

import com.arcrevisor.servette.config.StorageProperties
import com.arcrevisor.servette.model.catalog.QualityTier
import com.arcrevisor.servette.service.catalog.AudioFileService
import com.arcrevisor.servette.service.catalog.album.AlbumService
import com.arcrevisor.servette.service.catalog.artist.ArtistService
import org.springframework.core.io.FileSystemResource
import org.springframework.core.io.Resource
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.http.MediaTypeFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.nio.file.Files
import java.nio.file.Path
import java.util.UUID
import kotlin.io.path.Path
import kotlin.io.path.exists
import kotlin.io.path.isRegularFile

@RestController
@RequestMapping("/api/files")
class FileStreamController(
    private val albumService: AlbumService,
    private val artistService: ArtistService,
    private val audioFileService: AudioFileService,
    storageProperties: StorageProperties,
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
        @RequestParam(required = false) size: Int? = null
    ): ResponseEntity<Resource> {
        val artist = artistService.getArtist(UUID.fromString(artistId))

        val filePath = buildVariableFilePath(
            startPath = startPath,
            bucket = artist.imgBucket,
            storageKey = artist.imgStorageKey,
            size = size,
        )

        return fileResourceStream(filePath)
    }

    @GetMapping("/covers/album/{albumId}")
    fun getAlbumCover(
        @PathVariable albumId: String,
        @RequestParam(required = false) size: Int? = null
    ) : ResponseEntity<Resource> {
        val album = albumService.getAlbum(UUID.fromString(albumId))

        val filePath = buildVariableFilePath(
            startPath = startPath,
            bucket = album.imgBucket,
            storageKey = album.imgStorageKey,
            size = size
        )

        return fileResourceStream(filePath)
    }

    private fun fileResourceStream(
        filePath: Path
    ): ResponseEntity<Resource> {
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

    private fun buildVariableFilePath(
        startPath: Path,
        bucket: String?,
        storageKey: String?,
        size: Int?,
    ): Path {
        val basePath = startPath
            .resolve(requireNotNull(bucket).trim('/', '\\'))

        val originalPath = basePath
            .resolve(requireNotNull(storageKey).trimStart('/', '\\'))

        val allowedSizes = setOf(240, 480, 720, 1080)

        if (size == null || size !in allowedSizes) {
            return originalPath
        }

        val file = originalPath.fileName.toString()

        val dotIdx = file.lastIndexOf('.')

        val renamedFile = if (dotIdx != -1) {
            "${file.substring(0, dotIdx)}_${size}${file.substring(dotIdx)}"
        } else {
            "${file}_${size}"
        }

        val variantPath = originalPath.resolveSibling(renamedFile).normalize()

        return if (Files.exists(variantPath)) variantPath else originalPath
    }
}