package com.arcrevisor.servette.dto.catalog

import com.fasterxml.jackson.annotation.JsonProperty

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

data class ArtistReferenceSong(
    @JsonProperty("artist_id") val artistId: String,
    @JsonProperty("name") val name: String,
    @JsonProperty("role") val role: String
)

data class ArtistReferenceAlbum(
    @JsonProperty("artist_id") val artistId: String,
    @JsonProperty("name") val name: String
)

data class ArtistResponse(
    @JsonProperty("artist_id") val artistId: String,
    @JsonProperty("name") val name: String,
    @JsonProperty("verified_at") val verifiedAt: String
)