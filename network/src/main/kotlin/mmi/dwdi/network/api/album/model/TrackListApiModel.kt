package mmi.dwdi.network.api.album.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mmi.dwdi.network.api.album.model.TrackApiModel

@Serializable
data class TrackListApiModel(
    @SerialName("tracks") val tracks: List<TrackApiModel>,
)
