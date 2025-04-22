package mmi.dwdi.network.api.album.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AlbumListApiModel(
    @SerialName("album") val album: List<AlbumApiModel>,
)
