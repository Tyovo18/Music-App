package mmi.dwdi.network.api.album.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mmi.dwdi.network.api.album.model.TrackApiModel

@Serializable
data class TrackListApiModel(
    @SerialName("track") val track: List<TrackApiModel>,
)
