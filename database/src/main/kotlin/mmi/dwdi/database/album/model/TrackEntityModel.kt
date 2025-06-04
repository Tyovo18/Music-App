package mmi.dwdi.database.album.model

import kotlinx.serialization.Serializable
import mmi.dwdi.domain.album.model.Artist
import mmi.dwdi.domain.album.model.Track

@Serializable
data class TrackEntityModel(
    val name: String,
    val duration: Int? = null,
)

fun TrackEntityModel.toDomainModel() = Track(
    name = this.name,
    duration = this.duration,
    artist = Artist(name = ""),
)


fun Track.toEntityModel() = TrackEntityModel(
    name = this.name,
    duration = this.duration,
)
