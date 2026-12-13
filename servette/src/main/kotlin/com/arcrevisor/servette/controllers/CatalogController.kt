package com.arcrevisor.servette.controllers

import com.arcrevisor.servette.dto.catalog.AlbumResponse
import com.arcrevisor.servette.dto.catalog.AlbumSongResponse
import com.arcrevisor.servette.dto.catalog.ArtistAlbumResponse
import com.arcrevisor.servette.dto.catalog.ArtistReferenceAlbum
import com.arcrevisor.servette.dto.catalog.ArtistReferenceSong
import com.arcrevisor.servette.dto.catalog.ArtistResponse
import com.arcrevisor.servette.dto.catalog.ArtistSongResponse
import com.arcrevisor.servette.dto.catalog.DetailedAlbumResponse
import com.arcrevisor.servette.dto.catalog.DetailedArtistResponse
import com.arcrevisor.servette.dto.catalog.SongResponse
import com.arcrevisor.servette.model.catalog.ArtistSong
import com.arcrevisor.servette.service.catalog.AlbumService
import com.arcrevisor.servette.service.catalog.ArtistAlbumService
import com.arcrevisor.servette.service.catalog.ArtistService
import com.arcrevisor.servette.service.catalog.ArtistSongService
import com.arcrevisor.servette.service.catalog.SongService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/api/catalog")
class CatalogController(
    val songService: SongService,
    private val artistSongService: ArtistSongService,
    private val artistService: ArtistService,
    private val albumService: AlbumService,
    private val artistAlbumService: ArtistAlbumService
) {
    @GetMapping("/songs/suggested")
    fun getSuggestedSongs(): List<SongResponse> {
        val songs = songService.getSuggestedSongs()
        var songDTOs: List<SongResponse> = emptyList()

        songDTOs = songs.map{ song ->
            val returnArtists = artistSongService
                .getSongArtists(song)
                .sortedWith(compareBy<ArtistSong> { it.role }
                    .thenBy { requireNotNull(it.artist).name })
                .map { artist ->
                    ArtistReferenceSong(
                    artistId = requireNotNull(artist.artist).artistId.toString(),
                    name = requireNotNull(artist.artist).name ?: "Unknown artist",
                    role = artist.role.toString()
                )
            }

            SongResponse(
                songId = song.songId.toString(),
                albumId = requireNotNull(song.album).albumId.toString(),
                title = song.title ?: "Untitled",
                durationMs = song.durationMs ?: 0,
                explicit = song.explicit ?: false,
                artists = returnArtists
            )
        }

        return songDTOs
    }

    @GetMapping("/artists/suggested")
    fun getSuggestedArtists(): List<ArtistResponse> {
        val artists = artistService.getSuggestedArtists()
        var artistDTOs: List<ArtistResponse> = emptyList()

        artistDTOs = artists.map { artist ->
            ArtistResponse(
                artistId = artist.artistId.toString(),
                name = artist.name ?: "Unknown artist",
                verifiedAt = artist.verifiedAt.toString(),
            )
        }

        return artistDTOs
    }

    @GetMapping("/albums/suggested")
    fun getSuggestedAlbum(): List<AlbumResponse> {
        val albums = albumService.getSuggestedAlbums()
        val albumDTOs = albums.map { album ->
            val returnArtists: List<ArtistReferenceAlbum> = artistAlbumService
                .getAlbumArtists(album)
                .sortedWith (
                    compareBy { requireNotNull(it.artist).name }
                ).map { artist ->
                    ArtistReferenceAlbum(
                        artistId = requireNotNull(artist.artist).artistId.toString(),
                        name = requireNotNull(artist.artist).name ?: "Unknown artist"
                    )
                }

            AlbumResponse(
                albumId = album.albumId.toString(),
                title = album.title ?: "Unknown album",
                artists = returnArtists
            )
        }

        return albumDTOs
    }

    @GetMapping("/albums/detailed/{album_id}")
    fun getDetailedAlbum( @PathVariable("album_id" ) albumId: String ) : DetailedAlbumResponse {
        val album = albumService.getAlbum(UUID.fromString(albumId))
        val albumArtists = artistAlbumService.getAlbumArtists(album)
        val albumSongs = songService.getAlbumSongs(album)

        val returnArtists = albumArtists.map { artist ->
            ArtistReferenceAlbum(
                artistId = requireNotNull(artist.artist).artistId.toString(),
                name = requireNotNull(artist.artist).name ?: "Unknown artist"
            )
        }

        val returnSongs = albumSongs.sortedBy { it.trackNum ?: Int.MAX_VALUE }.map { song ->
            val returnSongArtists = artistSongService
                .getSongArtists(song)
                .sortedWith(compareBy<ArtistSong> { it.role }
                    .thenBy { requireNotNull(it.artist).name })
                .map { artist ->
                    ArtistReferenceSong(
                        artistId = requireNotNull(artist.artist).artistId.toString(),
                        name = requireNotNull(artist.artist).name ?: "Unknown artist",
                        role = artist.role.toString()
                    )
                }

            AlbumSongResponse(
                songId = song.songId.toString(),
                albumId = requireNotNull(song.album).albumId.toString(),
                trackNum = requireNotNull(song.trackNum),
                title = song.title ?: "Untitled",
                durationMs = song.durationMs ?: 0,
                artists = returnSongArtists,
                explicit = song.explicit ?: false,
            )
        }


        return DetailedAlbumResponse(
            albumId = album.albumId.toString(),
            title = album.title ?: "Unknown album",
            releaseDate = album.releaseDate.toString(),
            type = album.type.toString(),
            totalTracks = album.totalTracks!!,
            durationMs = album.durationMs!!,
            albumSongs = returnSongs,
            artists = returnArtists,
        )
    }

    @GetMapping("/artists/detailed/{artist_id}")
    fun getDetailedArtist( @PathVariable("artist_id") artistId: String ) : DetailedArtistResponse {
        val artist = artistService.getArtist(UUID.fromString(artistId))
        val artistSongs = songService.getArtistSongs(artist)
        val artistAlbums = artistAlbumService.getArtistAlbums(artist)

        val returnArtistSongs = artistSongs.map { song ->
            val returnSongArtists = artistSongService
                .getSongArtists(song)
                .sortedWith(compareBy<ArtistSong> { it.role }
                    .thenBy { requireNotNull(it.artist).name })
                .map { artist ->
                    ArtistReferenceSong(
                        artistId = requireNotNull(artist.artist).artistId.toString(),
                        name = requireNotNull(artist.artist).name ?: "Unknown artist",
                        role = artist.role.toString()
                    )
                }

            ArtistSongResponse(
                songId = song.songId.toString(),
                albumId = song.album?.albumId.toString(),
                title = song.title ?: "Unknown artist",
                totalPlays = song.stats?.totalPlays ?: 0,
                durationMs = song.durationMs ?: 0,
                artists = returnSongArtists,
                explicit = song.explicit ?: false,
            )
        }

        val returnArtistAlbums = artistAlbums.map { artistAlbum ->
            ArtistAlbumResponse(
                albumId = requireNotNull(artistAlbum.album).albumId.toString(),
                title = requireNotNull(artistAlbum.album).title ?: "Unknown album",
                type = requireNotNull(artistAlbum.album).type.toString(),
                totalTracks = requireNotNull(artistAlbum.album).totalTracks ?: 0,
                releaseDate = requireNotNull(artistAlbum.album).releaseDate.toString(),
            )
        }

        return DetailedArtistResponse(
            artistId = requireNotNull(artist.artistId).toString(),
            name = artist.name ?: "Unknown artist",
            biography = artist.biography.toString(),
            country = artist.country ?: "Unknown country",
            formedYear = artist.formedYear ?: 404,
            verifiedAt = artist.verifiedAt.toString(),
            topSongs = returnArtistSongs,
            albums = returnArtistAlbums
        )
    }
}