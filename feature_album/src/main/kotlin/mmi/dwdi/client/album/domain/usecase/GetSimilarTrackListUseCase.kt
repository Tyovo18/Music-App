package mmi.dwdi.client.album.domain.usecase

import mmi.dwdi.domain.album.repository.AlbumRepository
import mmi.dwdi.domain.album.model.Track
import javax.inject.Inject

internal class GetSimilarTrackListUseCase @Inject constructor(
    private val albumRepository: AlbumRepository,
) {

    suspend operator fun invoke(trackName: String, artistName: String): Result<List<Track>> {
        return albumRepository
            .getTracks(trackName, artistName)
            .onSuccess { tracks ->
                tracks.filter { it.artist.name != "Bob Marley" }
            }
    }
}
