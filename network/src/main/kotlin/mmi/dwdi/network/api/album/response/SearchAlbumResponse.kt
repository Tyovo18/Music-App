package mmi.dwdi.network.api.album.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mmi.dwdi.network.api.album.model.SearchAlbumResultsApiModel

@Serializable
data class SearchAlbumResponse(
    @SerialName("results") val results: SearchAlbumResultsApiModel,
)
