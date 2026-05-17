package com.example.yakshaganaloka.data.model

/**
 * Represents a Yakshagana performance event.
 */
data class Event(
    val id: String,
    val melaName: String,
    val playName: String = "",
    val locationName: String,
    val venue: String = "",
    val dateMs: Long,
    val timeString: String = "8:00 PM",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val isTonight: Boolean = false,
    val imageUrl: String = ""
)

/**
 * Represents a Yakshagana artist - Bhagavata, Vesha artist, Maddalegara, etc.
 */
data class Artist(
    val id: String,
    val name: String,
    val nameKannada: String = "",
    val role: String,
    val mela: String = "",
    val yearsActive: String = "",
    val awards: List<String> = emptyList(),
    val famousVeshas: List<String> = emptyList(),
    val veshaImages: List<VeshaImage> = emptyList(),
    val description: String = "",
    val profileImageUrl: String = ""
)

/**
 * Represents a Vesha (role/costume) image with metadata.
 */
data class VeshaImage(
    val url: String,
    val veshaName: String,
    val playName: String = ""
)

/**
 * Represents a Yakshagana Mela (troupe).
 */
data class Mela(
    val id: String,
    val name: String,
    val region: String,
    val description: String = "",
    val imageUrl: String = ""
)

/**
 * Represents a radio track - dialogues, songs, Talamaddale recordings.
 */
data class RadioTrack(
    val id: String,
    val title: String,
    val artistName: String,
    val description: String,
    val durationText: String,
    val category: String, // "Dialogue", "Song", "Talamaddale"
    val url: String,
    val thumbnailUrl: String = ""
)
