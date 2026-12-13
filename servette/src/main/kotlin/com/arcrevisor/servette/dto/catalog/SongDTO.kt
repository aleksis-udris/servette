package com.arcrevisor.servette.dto.catalog

import com.fasterxml.jackson.annotation.JsonProperty

data class SongResponse (
    @JsonProperty("song_id") val songId: String,
    @JsonProperty("album_id") val albumId: String,
    @JsonProperty("title") val title: String,
    @JsonProperty("duration_ms") val durationMs: Int,
    @JsonProperty("explicit") val explicit: Boolean,
    @JsonProperty("artists") val artists: List<ArtistReferenceSong>,
)

data class AlbumSongResponse (
    @JsonProperty("song_id") val songId: String,
    @JsonProperty("album_id") val albumId: String,
    @JsonProperty("title") val title: String,
    @JsonProperty("track_num") val trackNum: Int,
    @JsonProperty("duration_ms") val durationMs: Int,
    @JsonProperty("artists") val artists: List<ArtistReferenceSong>,
    @JsonProperty("explicit") val explicit: Boolean,
)

data class ArtistSongResponse (
    @JsonProperty("song_id") val songId: String,
    @JsonProperty("album_id") val albumId: String,
    @JsonProperty("title") val title: String,
    @JsonProperty("total_plays") val totalPlays: Long,
    @JsonProperty("duration_ms") val durationMs: Int,
    @JsonProperty("artists") val artists: List<ArtistReferenceSong>,
    @JsonProperty("explicit") val explicit: Boolean,
)