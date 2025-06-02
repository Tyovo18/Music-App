package mmi.dwdi.client.album.domain.usecase

import mmi.dwdi.domain.album.repository.AlbumRepository
import javax.inject.Inject

internal class SetAlbumFavoriteUseCase @Inject constructor(
    private val albumRepository: AlbumRepository,
) {

    suspend operator fun invoke(
        artistName: String,
        albumName: String,
        mbId: String?,
        fav: Boolean,
    ): Result<Unit> = albumRepository.updateAlbumFav(artistName, albumName, mbId, fav)
}
