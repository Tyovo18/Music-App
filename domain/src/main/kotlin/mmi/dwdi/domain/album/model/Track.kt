package mmi.dwdi.domain.album.model

data class Artist(
    val name: String
)

data class Track(
    val name: String,
    val duration: Int? = null,
    val artist: Artist
)

fun Track.artistName(): String = artist.name
