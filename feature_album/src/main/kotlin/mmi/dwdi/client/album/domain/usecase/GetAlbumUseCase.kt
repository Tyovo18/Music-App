package mmi.dwdi.client.album.domain.usecase

import mmi.dwdi.domain.album.model.Album
import mmi.dwdi.domain.album.repository.AlbumRepository
import javax.inject.Inject

internal class GetAlbumUseCase @Inject constructor(
    private val albumRepository: AlbumRepository,
) {

    suspend operator fun invoke(
        artistName: String,
        albumName: String,
        mbId: String?,
    ): Result<Album> = albumRepository.getAlbumInfo(artistName, albumName, mbId)
}
