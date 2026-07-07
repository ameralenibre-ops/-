package com.example.data.model

import java.io.Serializable

data class Anime(
    val id: String,
    val title: String,
    val genre: String,
    val seasons: Int,
    val episodes: Int,
    val image: String,
    val video_id: String,
    val director: String,
    val releaseYear: String,
    val description: String,
    val episodesList: List<Episode> = emptyList()
) : Serializable

data class Episode(
    val id: String,
    val title: String,
    val duration: String,
    val videoUrl: String
) : Serializable
