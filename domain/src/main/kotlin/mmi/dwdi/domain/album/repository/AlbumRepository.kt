package mmi.dwdi.domain.album.repository

import mmi.dwdi.domain.album.model.Album
import mmi.dwdi.domain.album.model.Track


interface AlbumRepository {

    suspend fun getAlbumInfo(artistName: String, albumName: String, mbId: String?): Result<Album>

    suspend fun searchAlbum(phrase: String?): Result<List<Album>>

    suspend fun updateAlbumFav(artistName: String, albumName: String, mbId: String?, fav: Boolean): Result<Unit>

    suspend fun getTracks(trackName: String, artistName: String): Result<List<Track>>
}
