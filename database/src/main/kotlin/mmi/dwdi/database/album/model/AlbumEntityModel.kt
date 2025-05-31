package mmi.dwdi.database.album.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import kotlinx.serialization.json.Json
import mmi.dwdi.domain.album.model.Album

@Entity(tableName = "albums")
@TypeConverters(
    AlbumImageEntityTypeConverter::class,
    AlbumTrackEntityTypeConverter::class,
    AlbumTagEntityTypeConverter::class,
)
data class AlbumEntityModel(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val mbId: String,
    val name: String,
    val artist: String,
    val images: List<ImageEntityModel> = listOf(),
    val tracks: List<TrackEntityModel>?,
    val tags: List<TagEntityModel>?,
    @ColumnInfo(defaultValue = "0") val fav: Boolean,
)

fun AlbumEntityModel.toDomainModel() =
    Album(
        this.name,
        this.artist,
        this.mbId,
        this.images.mapNotNull { it.toDomainModel() },
        this.tracks?.map { it.toDomainModel() },
        this.tags?.map { it.toDomainModel() },
        this.fav,
    )

fun Album.toEntityModel() = AlbumEntityModel(
    mbId = this.mbId ?: "",
    name = this.name,
    artist = this.artist,
    images = this.images.mapNotNull { it.toEntityModel() },
    tracks = this.tracks?.map { it.toEntityModel() },
    tags = this.tags?.map { it.toEntityModel() },
    fav = this.fav,
)

internal class AlbumImageEntityTypeConverter {
    @TypeConverter
    fun stringToList(data: String?) =
        data?.let { Json.decodeFromString<List<ImageEntityModel>>(it) } ?: listOf()

    @TypeConverter
    fun listToString(someObjects: List<ImageEntityModel>): String =
        Json.encodeToString(someObjects)
}

internal class AlbumTrackEntityTypeConverter {
    @TypeConverter
    fun stringToList(data: String?) =
        data?.let { Json.decodeFromString<List<TrackEntityModel>>(it) } ?: listOf()

    @TypeConverter
    fun listToString(someObjects: List<TrackEntityModel>): String =
        Json.encodeToString(someObjects)
}

internal class AlbumTagEntityTypeConverter {
    @TypeConverter
    fun stringToList(data: String?) =
        data?.let { Json.decodeFromString<List<TagEntityModel>>(it) } ?: listOf()

    @TypeConverter
    fun listToString(someObjects: List<TagEntityModel>): String =
        Json.encodeToString(someObjects)
}
