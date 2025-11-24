package com.example.modifymobile.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.modifymobile.core.Constants
import com.example.modifymobile.models.Song
import com.example.modifymobile.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SongsViewModel : ViewModel() {

    private val _songs = MutableLiveData<List<Song>>()
    val songs: LiveData<List<Song>> = _songs

    fun loadSongs(playlistId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitClient.apiService.getPlaylistTracks(
                    playlistId = playlistId,
                    apiKey = Constants.API_KEY,
                    apiHost = Constants.API_HOST
                )
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful) {
                        val songList = response.body()?.items?.map { it.track }
                        _songs.value = songList ?: emptyList()
                    } else {
                        Log.e("SongsViewModel", "API Error: ${response.code()} - ${response.message()}")
                        _songs.value = emptyList()
                    }
                }
            } catch (e: Exception) {
                Log.e("SongsViewModel", "Network Error: ", e)
                withContext(Dispatchers.Main) {
                    _songs.value = emptyList()
                }
            }
        }
    }
}