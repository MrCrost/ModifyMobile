package com.example.modifymobile.network

import com.example.modifymobile.models.PlaylistTracksResponse
import com.example.modifymobile.models.SpotifySearchResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface ApiService {

    @GET("search/")
    suspend fun searchPlaylists(
        @Query("q") query: String,
        @Query("type") type: String = "playlist",
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 10,
        @Query("numberOfTopResults") numberOfTopResults: Int = 5,
        @Header("X-RapidAPI-Key") apiKey: String,
        @Header("X-RapidAPI-Host") apiHost: String
    ): Response<SpotifySearchResponse>

    @GET("playlist_tracks/")
    suspend fun getPlaylistTracks(
        @Query("id") playlistId: String,
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 100,
        @Header("X-RapidAPI-Key") apiKey: String,
        @Header("X-RapidAPI-Host") apiHost: String
    ): Response<PlaylistTracksResponse>

}