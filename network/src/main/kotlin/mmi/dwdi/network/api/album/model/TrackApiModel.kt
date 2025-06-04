package mmi.dwdi.network.api.album.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mmi.dwdi.domain.album.model.Track
import mmi.dwdi.domain.album.model.Artist

@Serializable
data class TrackApiModel(
    @SerialName("name") val name: String,
    @SerialName("duration") val duration: Int? = null,
    @SerialName("artist") val artist: ArtistApiModel

)

fun TrackApiModel.toDomainModel() = Track(
    name = this.name,
    duration = this.duration,
    artist = this.artist.toDomainModel()
)


@Serializable
data class ArtistApiModel(
    @SerialName("name") val name: String,
)

fun ArtistApiModel.toDomainModel() = Artist(
    name = this.name
)

