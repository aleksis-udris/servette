package com.arcrevisor.servette.repository.catalog.song

import com.arcrevisor.servette.model.catalog.album.Album
import com.arcrevisor.servette.model.catalog.artist.Artist
import com.arcrevisor.servette.model.catalog.song.Song
import org.springframework.data.domain.Sort
import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface SongRepository : JpaRepository<Song, UUID> {
    fun findAllByTitleContainingIgnoreCase(title: String): List<Song>

    fun findSongBySongId(songId: UUID): Song?

    fun findAllByAlbum(
        album: Album,
        sort: Sort = Sort.by(Sort.Direction.DESC, "trackNum")
    ): List<Song>

    @EntityGraph(attributePaths = ["album"])
    fun findTop16By(): List<Song>

    @EntityGraph(attributePaths = ["stats"])
    fun findTop5ByArtistSongsArtistOrderByStatsTotalPlaysDesc(artist: Artist): List<Song>

    fun album(album: Album): MutableList<Song>
}