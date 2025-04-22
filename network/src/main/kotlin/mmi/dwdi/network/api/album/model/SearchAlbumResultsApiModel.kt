package mmi.dwdi.network.api.album.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchAlbumResultsApiModel(
    @SerialName("albummatches") val albumMatches: AlbumListApiModel,
)
