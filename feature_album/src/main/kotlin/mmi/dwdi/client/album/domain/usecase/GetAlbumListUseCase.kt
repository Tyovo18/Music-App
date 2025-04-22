package mmi.dwdi.client.album.domain.usecase

import mmi.dwdi.domain.album.repository.AlbumRepository
import mmi.dwdi.domain.album.model.Album
import javax.inject.Inject

internal class GetAlbumListUseCase @Inject constructor(
    private val albumRepository: AlbumRepository,
) {

    suspend operator fun invoke(query: String?): Result<List<Album>> {
        val result = albumRepository
            .searchAlbum(query)
            .onSuccess { albums ->
                albums.filter { it.getDefaultImageUrl() != null }
            }

        return result
    }
}
