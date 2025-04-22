package mmi.dwdi.database.album

import androidx.room.Database
import androidx.room.RoomDatabase
import mmi.dwdi.database.album.model.AlbumEntityModel

@Database(entities = [AlbumEntityModel::class], version = 1, exportSchema = false)
abstract class AlbumDatabase : RoomDatabase() {

    abstract fun albums(): AlbumDao
}
