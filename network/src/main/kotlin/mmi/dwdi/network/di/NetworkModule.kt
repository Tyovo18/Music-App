package mmi.dwdi.network.di

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import mmi.dwdi.network.api.album.service.ApiResultAdapterFactory
import mmi.dwdi.client.network.BuildConfig
import mmi.dwdi.network.AuthenticationInterceptor
import mmi.dwdi.network.api.album.service.AlbumRetrofitService
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import timber.log.Timber
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    companion object {

        @Singleton
        @Provides
        fun provideAuthenticationInterceptor(): AuthenticationInterceptor = AuthenticationInterceptor(apiKey = BuildConfig.API_TOKEN)

        @Singleton
        @Provides
        fun provideHttpLoggingInterceptor(): HttpLoggingInterceptor = HttpLoggingInterceptor { message ->
            Timber.d("Http: $message")
        }.apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        @Singleton
        @Provides
        fun provideOkHttpClient(
            loggingInterceptor: HttpLoggingInterceptor,
            authenticatorInterceptor: AuthenticationInterceptor,
            //userAgentInterceptor: UserAgentInterceptor,
        ): OkHttpClient = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .addInterceptor(authenticatorInterceptor)
            //.addInterceptor(userAgentInterceptor)
            .build()


        @Singleton
        @Provides
        fun provideRetrofitClient(
            okHttpClient: OkHttpClient,
        ): Retrofit {
            val contentType = "application/json".toMediaType()

            val json = kotlinx.serialization.json.Json {
                // By default Kotlin serialization will serialize all of the keys present in JSON object and throw an
                // exception if given key is not present in the Kotlin class. This flag allows to ignore JSON fields
                ignoreUnknownKeys = true
            }

            return Retrofit.Builder()
                .baseUrl(BuildConfig.API_BASE_URL)
                .client(okHttpClient)
                .addConverterFactory(json.asConverterFactory(contentType))
                .addCallAdapterFactory(ApiResultAdapterFactory())
                .build()
        }

        @Provides
        @Singleton
        fun provideApiService(retrofit: Retrofit): AlbumRetrofitService= retrofit.create(AlbumRetrofitService::class.java)
    }
}
