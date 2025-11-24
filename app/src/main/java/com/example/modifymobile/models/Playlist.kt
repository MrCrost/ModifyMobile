package com.example.modifymobile.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable

// --- Modelos para la BÚSQUEDA DE PLAYLISTS ---

data class SpotifySearchResponse(
    @SerializedName("playlists")
    val playlists: Playlists
)

data class Playlists(
    @SerializedName("items")
    val items: List<PlaylistItem>
)

data class PlaylistItem(
    @SerializedName("data")
    val data: PlaylistData
) : Serializable // <-- Hacemos que se pueda pasar entre componentes

data class PlaylistData(
    @SerializedName("uri")
    val uri: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("description")
    val description: String,
    @SerializedName("images")
    val images: PlaylistImages
) : Serializable

data class PlaylistImages(
    @SerializedName("items")
    val items: List<ImageItem>
) : Serializable

data class ImageItem(
    @SerializedName("sources")
    val sources: List<ImageSource>
) : Serializable

data class ImageSource(
    @SerializedName("url")
    val url: String
) : Serializable



