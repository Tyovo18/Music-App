package mmi.dwdi.database.album.model

import kotlinx.serialization.Serializable
import mmi.dwdi.domain.album.model.Image

@Serializable
data class ImageEntityModel(
    val url: String,
    val size: ImageSizeEntityModel,
)

fun ImageEntityModel.toDomainModel() =
    this.size.toDomainModel()?.let { Image(this.url, it) }



fun Image.toEntityModel() =
    this.size.toEntityModel()?.let { ImageEntityModel(this.url, it) }
