package com.example.modifymobile.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.modifymobile.R
import com.example.modifymobile.models.Song

class AdapterSong(private var songs: List<Song>) : RecyclerView.Adapter<AdapterSong.SongViewHolder>() {

    private var onItemClickListener: ((Song) -> Unit)? = null

    fun setOnItemClickListener(listener: (Song) -> Unit) {
        onItemClickListener = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SongViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_song, parent, false)
        return SongViewHolder(view)
    }

    override fun onBindViewHolder(holder: SongViewHolder, position: Int) {
        val song = songs[position]
        holder.bind(song)
        holder.itemView.setOnClickListener {
            onItemClickListener?.invoke(song)
        }
    }

    override fun getItemCount(): Int = songs.size

    fun updateSongs(newSongs: List<Song>) {
        songs = newSongs
        notifyDataSetChanged()
    }

    class SongViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val songTitle: TextView = itemView.findViewById(R.id.tvSongTitle)
        private val artistName: TextView = itemView.findViewById(R.id.tvArtistName)
        private val songCover: ImageView = itemView.findViewById(R.id.ivSongCover)

        fun bind(song: Song) {
            songTitle.text = song.name
            artistName.text = song.artists.joinToString(", ") { it.name }
            if (song.album.images.isNotEmpty()) {
                Glide.with(itemView.context)
                    .load(song.album.images[0].url)
                    .into(songCover)
            }
        }
    }
}