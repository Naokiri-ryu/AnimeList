package com.example.animelist

data class Anime(
    val id: Int,
    val title: String,
    val genre: String,
    val episodes: Int,
    val rating: Float,
    val status: String, // "Ongoing" or "Completed"
    val synopsis: String,
    val imageUrl: String = "",
    var isFavorite: Boolean = false
)