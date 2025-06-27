package mmi.dwdi.client.album.domain.usecase

import kotlinx.coroutines.test.runTest
import mmi.dwdi.domain.album.model.Album
import mmi.dwdi.domain.album.model.Artist
import mmi.dwdi.domain.album.model.Track
import mmi.dwdi.domain.album.repository.AlbumRepository
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

internal class GetSimilarTrackListUseCaseTest {

    /**
     * This test should return non filtered list,
     * containing the given artist
     */
    @Test
    fun should_return_non_filtered_track_list() = runTest {
        // Given
        val trackRepository = FakeAlbumRepositoryImpl()
        val getSimilarTracksUsecase = GetSimilarTrackListUseCase(trackRepository)

        // When
        val useCaseResult = getSimilarTracksUsecase("track-0", "artist-1")

        // Then
        val result = useCaseResult.getOrThrow()
        assertEquals(3, result.size)
    }

    /**
     * This test should return filtered list,
     * not containing given artist.
     */
    @Test
    fun should_return_filtered_track_list() = runTest {
        // Given
        val trackRepository = FakeAlbumRepositoryImpl()
        val getSimilarTracksUsecase = GetSimilarTrackListUseCase(trackRepository)

        // When
        val useCaseResult = getSimilarTracksUsecase.invoke("track-0", "Bob Marley")

        // Then
        val result = useCaseResult.getOrThrow()
        assertEquals(2, result.size)
        assertFalse(result.any { it.artist.name == "Bob Marley" })
    }
}

internal class FakeAlbumRepositoryImpl : AlbumRepository {
    override suspend fun getAlbumInfo(
        artistName: String,
        albumName: String,
        mbId: String?,
    ): Result<Album> {
        TODO("Not yet implemented")
    }

    override suspend fun searchAlbum(phrase: String?): Result<List<Album>> {
        TODO("Not yet implemented")
    }

    override suspend fun updateAlbumFav(
        artistName: String,
        albumName: String,
        mbId: String?,
        fav: Boolean
    ): Result<Unit> {
        TODO("Not yet implemented")
    }

    override suspend fun getTracks(
        trackName: String,
        artistName: String,
    ): Result<List<Track>> {
        return Result.success(testTracks)
    }
}

private val testTracks = listOf(
    Track(
        name = "track-1",
        artist = Artist(name = "Bob Marley"),
    ),
    Track(
        name = "track-2",
        artist = Artist(name = "artist-2"),
    ),
    Track(
        name = "track-3",
        artist = Artist(name = "artist-2"),
    ),
)
