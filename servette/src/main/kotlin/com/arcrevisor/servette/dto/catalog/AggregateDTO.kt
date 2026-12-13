package com.arcrevisor.servette.dto.catalog

import com.arcrevisor.servette.model.catalog.Album
import com.fasterxml.jackson.annotation.JsonProperty

data class DetailedAlbumResponse(
    @JsonProperty("album_id") val albumId: String,
    @JsonProperty("title") val title: String,
    @JsonProperty("release_date") val releaseDate: String,
    @JsonProperty("type") val type: String,
    @JsonProperty("total_tracks") val totalTracks: Int,
    @JsonProperty("duration_ms") val durationMs: Int,
    @JsonProperty("album_songs") val albumSongs: List<AlbumSongResponse>,
    @JsonProperty("artists") val artists: List<ArtistReferenceAlbum>
)

data class DetailedArtistResponse(
    @JsonProperty("artist_id") val artistId: String,
    @JsonProperty("name") val name: String,
    @JsonProperty("biography") val biography: String,
    @JsonProperty("country") val country: String,
    @JsonProperty("formed_year") val formedYear: Int,
    @JsonProperty("verified_at") val verifiedAt: String,
    @JsonProperty("top_songs") val topSongs: List<ArtistSongResponse>,
    @JsonProperty("albums") val albums: List<ArtistAlbumResponse>
)