package mmi.dwdi.network.api.album.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mmi.dwdi.network.api.album.model.AlbumApiModel

@Serializable
data class GetAlbumInfoResponse(
    @SerialName("album") val album: AlbumApiModel,
)
