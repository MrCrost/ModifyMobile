package com.example.modifymobile.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.modifymobile.core.Constants
import com.example.modifymobile.models.PlaylistItem
import com.example.modifymobile.network.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PlaylistsViewModel : ViewModel() {

    private var _playlistList = MutableLiveData<List<PlaylistItem>?>()
    val playlistList: LiveData<List<PlaylistItem>?> = _playlistList

    fun searchPlaylists(mood: String) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = RetrofitClient.apiService.searchPlaylists(
                    query = mood,
                    apiKey = Constants.API_KEY,
                    apiHost = Constants.API_HOST
                )
                withContext(Dispatchers.Main) {
                    if(response.isSuccessful) {
                        _playlistList.value = response.body()?.playlists?.items
                    } else {
                        Log.e("PlaylistsViewModel", "API Error: ${response.code()} - ${response.message()}")
                        _playlistList.value = null
                    }
                }
            } catch (e: Exception) {
                Log.e("PlaylistsViewModel", "Network Error: ", e)
                withContext(Dispatchers.Main) {
                    _playlistList.value = null
                }
            }
        }
    }
}