package mmi.dwdi.database.album

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import mmi.dwdi.database.album.model.AlbumEntityModel

@Dao
interface AlbumDao {

    @Query("SELECT * FROM albums")
    suspend fun getAll(): List<AlbumEntityModel>

    @Query("SELECT * FROM albums where artist = :artistName and name = :albumName and mbId = :mbId and fav = :fav")
    suspend fun getAlbum(artistName: String, albumName: String, mbId: String?, fav: Boolean): AlbumEntityModel

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlbums(albums: List<AlbumEntityModel>)

    @Query(" UPDATE albums SET fav = :fav WHERE artist = :artistName AND name = :albumName AND (:mbId IS NULL OR mbId = :mbId)")
    suspend fun updateAlbumFav(
        artistName: String,
        albumName: String,
        mbId: String?,
        fav: Boolean
    )

}
