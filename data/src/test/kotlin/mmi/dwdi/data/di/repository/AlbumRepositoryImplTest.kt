package mmi.dwdi.data.di.repository

import kotlinx.coroutines.test.runTest
import mmi.dwdi.database.album.AlbumDao
import mmi.dwdi.database.album.model.*
import mmi.dwdi.network.ApiResult
import mmi.dwdi.network.api.album.model.*
import mmi.dwdi.network.api.album.response.GetAlbumInfoResponse
import mmi.dwdi.network.api.album.response.GetSimilarTracksResponse
import mmi.dwdi.network.api.album.response.SearchAlbumResponse
import mmi.dwdi.network.api.album.service.AlbumRetrofitService
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

internal class AlbumRepositoryImplTest {

    @Test
    fun testSearchAlbumSuccess() = runTest {
        // Given
        val fakeAlbumDao = FakeAlbumDao()
        val repo = AlbumRepositoryImpl(
            albumRetrofitService = FakeAlbumRetrofitService(),
            albumDao = fakeAlbumDao,
        )

        // When
        val result = repo.searchAlbum("test").getOrThrow()

        // Then
        assertEquals(2, result.size)

        val album1 = result[0]
        assertEquals("name-1", album1.name)
        assertEquals("artist-1", album1.artist)

        assertEquals(2, fakeAlbumDao.fakeAlbums.size)
    }

    @Test
    fun testGetAlbumSuccess() = runTest {

    }
}

// --- NETWORK ---

private class FakeAlbumRetrofitService : AlbumRetrofitService {
    override suspend fun searchAlbumAsync(
        phrase: String?,
        limit: Int
    ): ApiResult<SearchAlbumResponse> {
        return testSearchAlbumResponse
    }

    override suspend fun getAlbumInfoAsync(
        artistName: String,
        albumName: String,
        mbId: String?
    ): ApiResult<GetAlbumInfoResponse> {
        return ApiResult.Success(
            GetAlbumInfoResponse(testAlbum1)
        )
    }

    override suspend fun getTracksAsync(
        trackName: String,
        artistName: String,
    ): ApiResult<GetSimilarTracksResponse> {
        TODO("Not yet implemented")
    }

    private val testSearchAlbumResponse = ApiResult.Success(
        SearchAlbumResponse(
            results = SearchAlbumResultsApiModel(
                albumMatches = AlbumListApiModel(
                    album = listOf(testAlbum1, testAlbum2)
                )
            )
        )
    )
}

private val testAlbum1 = AlbumApiModel(
    mbId = "1",
    name = "name-1",
    artist = "artist-1",
    images = listOf(
        ImageApiModel(url = "image-url", size = ImageSizeApiModel.SMALL)
    ),
    tracks = TrackListApiModel(
        track = listOf(
            TrackApiModel(
                name = "track-1",
                duration = 1,
                artist = ArtistApiModel(
                    name = "artist-1"
                ),
            )
        )
    ),
    tags = TagListApiModel(
        tag = listOf(
            TagApiModel(
                name = "tag-1"
            )
        )
    )

)

val testAlbum2 = AlbumApiModel(
    mbId = "2",
    name = "name-2",
    artist = "artist-2",
    images = listOf(
        ImageApiModel(url = "image-url", size = ImageSizeApiModel.SMALL)
    ),
    tracks = TrackListApiModel(
        track = listOf(
            TrackApiModel(
                name = "track-1",
                duration = 1,
                artist = ArtistApiModel(
                    name = "artist-1"
                ),
            )
        )
    ),
    tags = TagListApiModel(
        tag = listOf(
            TagApiModel(
                name = "tag-2"
            )
        )
    )
)

// --- DATABASE ---

private class FakeAlbumDao: AlbumDao {
    val fakeAlbums = mutableListOf<AlbumEntityModel>()

    override suspend fun getAll(): List<AlbumEntityModel> {
        return fakeAlbums
    }

    override suspend fun getAlbum(
        artistName: String,
        albumName: String,
        mbId: String?,
    ): AlbumEntityModel {
        return testAlbumEntity1
    }

    override suspend fun insertAlbums(albums: List<AlbumEntityModel>) {
        fakeAlbums.addAll(albums)
    }

    override suspend fun updateAlbumFav(
        artistName: String,
        albumName: String,
        mbId: String?,
        fav: Boolean
    ) {

    }

}

val testAlbumEntity1 = AlbumEntityModel(
    id = 1,
    mbId = "1",
    name = "name",
    artist = "artist",
    images = emptyList(),
    tracks = emptyList(),
    tags = emptyList(),
    fav = false,
)
