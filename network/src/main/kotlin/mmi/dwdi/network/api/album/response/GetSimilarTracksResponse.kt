package mmi.dwdi.network.api.album.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mmi.dwdi.network.api.album.model.SearchAlbumResultsApiModel
import mmi.dwdi.network.api.album.model.TrackListApiModel

@Serializable
data class GetSimilarTracksResponse(
    @SerialName("similartracks") val similarTracks: TrackListApiModel,
)
