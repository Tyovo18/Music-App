package mmi.dwdi.network.api.album.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mmi.dwdi.domain.album.model.Track

@Serializable
data class TrackApiModel(
    @SerialName("name") val name: String,
    @SerialName("duration") val duration: Int? = null,
)

fun TrackApiModel.toDomainModel() = Track(
    name = this.name,
    duration = this.duration,
)
