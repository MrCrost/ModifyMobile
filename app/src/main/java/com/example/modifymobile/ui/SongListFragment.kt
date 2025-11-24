package com.example.modifymobile.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.modifymobile.databinding.FragmentSongListBinding
import com.example.modifymobile.viewmodel.SongsViewModel

class SongListFragment : Fragment() {

    private var _binding: FragmentSongListBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: SongsViewModel
    private lateinit var adapterSong: AdapterSong

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSongListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val playlistId = arguments?.getString("playlistId") ?: return
        val playlistName = arguments?.getString("playlistName")

        binding.tvPlaylistTitle.text = playlistName

        setupRecyclerView()
        setupClickListener()

        viewModel = ViewModelProvider(this).get(SongsViewModel::class.java)

        viewModel.songs.observe(viewLifecycleOwner) {
            adapterSong.updateSongs(it)
        }

        viewModel.loadSongs(playlistId)
    }

    private fun setupRecyclerView() {
        adapterSong = AdapterSong(emptyList())
        binding.songRecyclerView.apply {
            adapter = adapterSong
            layoutManager = LinearLayoutManager(context)
        }
    }

    private fun setupClickListener() {
        adapterSong.setOnItemClickListener { song ->
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(song.uri))
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(playlistId: String, playlistName: String): SongListFragment {
            val fragment = SongListFragment()
            val args = Bundle().apply {
                putString("playlistId", playlistId)
                putString("playlistName", playlistName)
            }
            fragment.arguments = args
            return fragment
        }
    }
}