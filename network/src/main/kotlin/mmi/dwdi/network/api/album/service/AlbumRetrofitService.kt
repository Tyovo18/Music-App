package mmi.dwdi.network.api.album.service

import mmi.dwdi.network.api.album.response.GetAlbumInfoResponse
import mmi.dwdi.network.api.album.response.SearchAlbumResponse
import mmi.dwdi.network.api.album.model.TrackListApiModel
import mmi.dwdi.network.ApiResult
import mmi.dwdi.network.api.album.response.GetSimilarTracksResponse
import retrofit2.http.POST
import retrofit2.http.Query

interface AlbumRetrofitService {

    @POST("./?method=album.search")
    suspend fun searchAlbumAsync(
        @Query("album") phrase: String?,
        @Query("limit") limit: Int = 60,
    ): ApiResult<SearchAlbumResponse>

    @POST("./?method=album.getInfo")
    suspend fun getAlbumInfoAsync(
        @Query("artist") artistName: String,
        @Query("album") albumName: String,
        @Query("mbid") mbId: String?,

    ): ApiResult<GetAlbumInfoResponse>

    @POST("./?method=track.getsimilar")
    suspend fun getTracksAsync(
        @Query("track") trackName: String,
        @Query("artist") artistName: String,
    ): ApiResult<GetSimilarTracksResponse>

}
