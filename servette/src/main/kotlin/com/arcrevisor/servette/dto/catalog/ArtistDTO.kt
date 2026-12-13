package com.arcrevisor.servette.dto.catalog

import com.fasterxml.jackson.annotation.JsonProperty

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