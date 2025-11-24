package com.example.modifymobile.ui

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.example.modifymobile.R
import com.example.modifymobile.databinding.ActivityPlaylistsBinding
import com.example.modifymobile.viewmodel.PlaylistsViewModel

class PlaylistsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPlaylistsBinding
    private lateinit var viewModel: PlaylistsViewModel
    private lateinit var adapterPlaylists: AdapterPlaylists

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlaylistsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val mood = intent.getStringExtra("EXTRA_MOOD")
        if (mood == null) {
            finish()
            return
        }

        binding.tvMood.text = "Playlists $mood"

        viewModel = ViewModelProvider(this)[PlaylistsViewModel::class.java]

        initRecyclerView()
        setupClickListener()

        viewModel.playlistList.observe(this) { playlists ->
            if (playlists != null) {
                adapterPlaylists.playlists = playlists
            }
            adapterPlaylists.notifyDataSetChanged()
        }

        viewModel.searchPlaylists(mood)
        setupOnBackPressed()
    }

    private fun initRecyclerView() {
        binding.playlistRecyclerView.layoutManager = GridLayoutManager(this, 2)
        adapterPlaylists = AdapterPlaylists(this, arrayListOf())
        binding.playlistRecyclerView.adapter = adapterPlaylists
    }

    private fun setupClickListener() {
        adapterPlaylists.setOnItemClickListener { playlist ->
            val playlistId = playlist.data.uri.substringAfterLast(":")
            val playlistName = playlist.data.name
            val fragment = SongListFragment.newInstance(playlistId, playlistName)
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
            showFragment(true)
        }
    }

    private fun showFragment(show: Boolean) {
        binding.fragmentContainer.isVisible = show
        binding.playlistRecyclerView.isVisible = !show
        binding.tvMood.isVisible = !show
    }

    private fun setupOnBackPressed() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.fragmentContainer.isVisible) {
                    supportFragmentManager.popBackStack()
                    showFragment(false)
                } else {
                    finish()
                }
            }
        })
    }
}
