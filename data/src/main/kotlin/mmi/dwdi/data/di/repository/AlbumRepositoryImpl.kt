package mmi.dwdi.data.di.repository

import mmi.dwdi.database.album.AlbumDao
import mmi.dwdi.database.album.model.toDomainModel
import mmi.dwdi.database.album.model.toEntityModel
import mmi.dwdi.domain.album.model.Album
import mmi.dwdi.domain.album.model.Track
import mmi.dwdi.domain.album.repository.AlbumRepository
//import mmi.dwdi.domain.album.repository.AlbumRepository
import mmi.dwdi.network.ApiResult
import mmi.dwdi.network.api.album.model.toDomainModel
import mmi.dwdi.network.api.album.service.AlbumRetrofitService
import timber.log.Timber
import javax.inject.Inject

internal class AlbumRepositoryImpl @Inject constructor(
    private val albumRetrofitService: AlbumRetrofitService,
    private val albumDao: AlbumDao,
) : AlbumRepository {

    override suspend fun searchAlbum(phrase: String?): Result<List<Album>> =
        when (val apiResult = albumRetrofitService.searchAlbumAsync(phrase)) {
            is ApiResult.Success -> {
                val albums = apiResult
                    .data
                    .results
                    .albumMatches
                    .album
                    .map { it.toDomainModel() }
                    .also { albums ->
                        val albumsEntityModels = albums.map { it.toEntityModel() }
                        albumDao.insertAlbums(albumsEntityModels)
                    }

                Result.success(albums)
            }

            is ApiResult.Error -> {
                Result.failure(Exception(apiResult.message))
            }

            is ApiResult.Exception -> {
                Timber.e(apiResult.throwable)

                val albums = albumDao
                    .getAll()
                    .map { it.toDomainModel() }

                Result.success(albums)
            }
        }

    override suspend fun getTracks(
        trackName: String,
        artistName: String
    ): Result<List<Track>> =
        when (val apiResult = albumRetrofitService.getTracksAsync(trackName, artistName)) {
            is ApiResult.Success -> {
                val tracks = apiResult
                    .data
                    .similarTracks
                    .track
                    .map { it.toDomainModel() }
                Result.success(tracks)
            }
            is ApiResult.Error -> {
                Result.failure(Exception(apiResult.message))
            }
            is ApiResult.Exception -> {
                Result.failure(Exception("Unknown error occurred"))
            }
        }



    override suspend fun getAlbumInfo(
        artistName: String,
        albumName: String,
        mbId: String?,
    ): Result<Album> =
        when (val apiResult = albumRetrofitService.getAlbumInfoAsync(artistName, albumName, mbId)) {
            is ApiResult.Success -> {
                val album = apiResult
                    .data
                    .album
                    .toDomainModel()

                try {
                    albumDao.getAlbum(artistName, albumName, mbId).let {
                        Result.success(
                            album.copy(fav = it.fav)
                        )
                    }
                } catch (_: Exception) {
                    Result.success(album)
                }
            }

            is ApiResult.Error -> {
                Result.failure(Exception(apiResult.message))
            }

            is ApiResult.Exception -> {
                Timber.e(apiResult.throwable)

                val album = albumDao
                    .getAlbum(artistName, albumName, mbId)
                    .toDomainModel()

                Result.success(album)
            }
        }

    override suspend fun updateAlbumFav(
        artistName: String,
        albumName: String,
        mbId: String?,
        fav: Boolean
    ): Result<Unit> =
        try {
            albumDao.updateAlbumFav(artistName, albumName, mbId, fav)
            Result.success(Unit)
        } catch (e: Exception) {
            Timber.e(e)
            Result.failure(e)
        }


}
