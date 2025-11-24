package com.example.modifymobile.models

import com.google.gson.annotations.SerializedName
import java.io.Serializable

// --- Modelos para OBTENER LAS CANCONES DE UNA PLAYLIST (Estructura corregida) ---

data class PlaylistTracksResponse(
    @SerializedName("items")
    val items: List<SongItemContainer>
)

/**
 * Contenedor para cada canción en la lista 'items'.
 * La información de la canción real está anidada dentro del objeto 'track'.
 */
data class SongItemContainer(
    @SerializedName("track")
    val track: Song
) : Serializable

/**
 * Representa una canción ('track') con su nombre, artistas y álbum.
 */
data class Song(
    @SerializedName("name")
    val name: String,
    @SerializedName("uri")
    val uri: String,
    @SerializedName("artists")
    val artists: List<Artist>,
    @SerializedName("album")
    val album: Album
) : Serializable

/**
 * Representa un artista. La API devuelve una lista de artistas para cada canción.
 */
data class Artist(
    @SerializedName("name")
    val name: String
) : Serializable

/**
 * Representa el álbum de la canción, que contiene las imágenes de la carátula.
 */
data class Album(
    @SerializedName("images")
    val images: List<AlbumImage>
) : Serializable

/**
 * Representa una de las imágenes del álbum, contiene la URL.
 */
data class AlbumImage(
    @SerializedName("url")
    val url: String
) : Serializable
