package mmi.dwdi.database.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import mmi.dwdi.database.album.AlbumDao
import mmi.dwdi.database.album.AlbumDatabase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DatabaseModule {

    companion object {

        @Singleton
        @Provides
        fun provideDataBase(@ApplicationContext context: Context): AlbumDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AlbumDatabase::class.java,
                "Albums.db"
            ).build()
        }

        @Provides
        fun provideAlbumDao(database: AlbumDatabase): AlbumDao = database.albums()
    }
}
