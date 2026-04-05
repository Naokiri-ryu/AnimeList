package com.example.animelist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import android.widget.ImageView
import com.bumptech.glide.load.DataSource
import com.bumptech.glide.load.engine.GlideException
import com.bumptech.glide.request.RequestListener
import com.bumptech.glide.request.target.Target
import android.graphics.drawable.Drawable

class AnimeAdapter(
    private var animeList: MutableList<Anime>,
    private val onItemClick: (Anime) -> Unit,
    private val onFavoriteClick: (Anime, Int) -> Unit
) : RecyclerView.Adapter<AnimeAdapter.AnimeViewHolder>() {

    private val avatarColors = listOf(
        "#E94560", "#8B5CF6", "#F59E0B", "#10B981", "#3B82F6",
        "#EC4899", "#06B6D4", "#F97316"
    )

    class AnimeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: CardView = itemView.findViewById(R.id.cardAnime)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvGenre: TextView = itemView.findViewById(R.id.tvGenre)
        val tvEpisodes: TextView = itemView.findViewById(R.id.tvEpisodes)
        val tvRating: TextView = itemView.findViewById(R.id.tvRating)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val btnFavorite: ImageButton = itemView.findViewById(R.id.btnFavorite)
        val tvInitial: TextView = itemView.findViewById(R.id.tvInitial)
        val ivPoster: ImageView = itemView.findViewById(R.id.ivPoster)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_anime, parent, false)
        return AnimeViewHolder(view)
    }

    override fun onBindViewHolder(holder: AnimeViewHolder, position: Int) {
        val anime = animeList[position]

        holder.tvTitle.text = anime.title
        holder.tvGenre.text = anime.genre
        holder.tvEpisodes.text = "📺 ${anime.episodes} eps"
        holder.tvRating.text = "⭐ ${anime.rating}/10"
        holder.tvStatus.text = anime.status
        holder.tvInitial.text = anime.title.take(2).uppercase()

        // Load gambar jika URL tersedia
        if (anime.imageUrl.isNotEmpty()) {
            holder.ivPoster.visibility = View.VISIBLE
            holder.tvInitial.visibility = View.GONE

            Glide.with(holder.itemView.context)
                .load(anime.imageUrl)
                .transition(DrawableTransitionOptions.withCrossFade()) // animasi fade
                .error(android.R.drawable.ic_menu_gallery)// jika error, fallback ke initial
                .listener(object : RequestListener<Drawable> {
                    override fun onLoadFailed(
                        e: GlideException?,
                        model: Any?,
                        target: Target<Drawable>,
                        isFirstResource: Boolean
                    ): Boolean {
                        // Gambar gagal → tampilkan initial lagi
                        holder.ivPoster.visibility = View.GONE
                        holder.tvInitial.visibility = View.VISIBLE
                        return false
                    }

                    override fun onResourceReady(
                        resource: Drawable,
                        model: Any,
                        target: Target<Drawable>?,
                        dataSource: DataSource,
                        isFirstResource: Boolean
                    ): Boolean {
                        return false
                    }
                })
                .into(holder.ivPoster)
        } else {
            // Tidak ada URL → tampilkan initial
            holder.ivPoster.visibility = View.GONE
            holder.tvInitial.visibility = View.VISIBLE
        }

        // Status badge color
        val statusColor = if (anime.status == "Ongoing")
            android.graphics.Color.parseColor("#10B981")
        else
            android.graphics.Color.parseColor("#3B82F6")
        holder.tvStatus.setTextColor(statusColor)

        // Avatar background color per item
        val color = avatarColors[position % avatarColors.size]
        val drawable = holder.tvInitial.background.mutate() as android.graphics.drawable.GradientDrawable
        drawable.setColor(android.graphics.Color.parseColor(color))

        // Favorite icon
        val favIcon = if (anime.isFavorite)
            R.drawable.ic_favorite_filled
        else
            R.drawable.ic_favorite_border
        holder.btnFavorite.setImageResource(favIcon)

        holder.cardView.setOnClickListener { onItemClick(anime) }
        holder.btnFavorite.setOnClickListener {
            val currentPosition = holder.adapterPosition
            if (currentPosition != RecyclerView.NO_POSITION) {
                val currentAnime = animeList[currentPosition]
                currentAnime.isFavorite = !currentAnime.isFavorite
                onFavoriteClick(currentAnime, currentPosition)
                notifyItemChanged(currentPosition)
            }
        }
    }

    override fun getItemCount() = animeList.size

    fun updateList(newList: MutableList<Anime>) {
        animeList = newList
        notifyDataSetChanged()
    }
}
