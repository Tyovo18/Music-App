package mmi.dwdi.data.di

import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import mmi.dwdi.data.di.repository.AlbumRepositoryImpl
import mmi.dwdi.database.album.AlbumDao
import mmi.dwdi.domain.album.repository.AlbumRepository
//import mmi.dwdi.domain.album.repository.AlbumRepository
import mmi.dwdi.network.api.album.service.AlbumRetrofitService
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Singleton
    @Binds
    internal abstract fun bindsAlbumRepository(impl: AlbumRepositoryImpl): AlbumRepository
}
