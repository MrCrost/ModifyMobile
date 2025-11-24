package com.example.modifymobile.ui

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.modifymobile.databinding.ItemPlaylistBinding
import com.example.modifymobile.models.PlaylistItem

class AdapterPlaylists(
    private val context: Context,
    var playlists: List<PlaylistItem>
) : RecyclerView.Adapter<AdapterPlaylists.PlaylistViewHolder>() {

    private var onItemClickListener: ((PlaylistItem) -> Unit)? = null

    fun setOnItemClickListener(listener: (PlaylistItem) -> Unit) {
        onItemClickListener = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaylistViewHolder {
        val binding = ItemPlaylistBinding.inflate(LayoutInflater.from(context), parent, false)
        return PlaylistViewHolder(binding)
    }

    override fun getItemCount(): Int = playlists.size

    override fun onBindViewHolder(holder: PlaylistViewHolder, position: Int) {
        val playlist = playlists[position]
        holder.bind(playlist)
        holder.itemView.setOnClickListener {
            onItemClickListener?.invoke(playlist)
        }
    }

    inner class PlaylistViewHolder(private val binding: ItemPlaylistBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(playlist: PlaylistItem) {
            binding.tvInfo.text = playlist.data.name
            Glide.with(context)
                .load(playlist.data.images.items.firstOrNull()?.sources?.firstOrNull()?.url)
                .centerCrop()
                .into(binding.ivImage)
        }
    }
}