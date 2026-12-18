package com.arcrevisor.servette.dto.catalog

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

data class AlbumResponse(
    @JsonProperty("album_id") val albumId: String,
    @JsonProperty("title") val title: String,
    @JsonProperty("artists") val artists: List<ArtistReferenceAlbum>
)

data class ArtistAlbumResponse(
    @JsonProperty("album_id") val albumId: String,
    @JsonProperty("title") val title: String,
    @JsonProperty("type") val type: String,
    @JsonProperty("total_tracks") val totalTracks: Int,
    @JsonProperty("release_date") val releaseDate: String,
)