package mmi.dwdi.database.album

import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RoomDatabase
import mmi.dwdi.database.album.model.AlbumEntityModel

@Database(
    entities = [AlbumEntityModel::class],
    version = 2,
    autoMigrations = [
        AutoMigration(from = 1, to = 2)
    ]
)
abstract class AlbumDatabase : RoomDatabase() {

    abstract fun albums(): AlbumDao
}
