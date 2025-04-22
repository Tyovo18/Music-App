package mmi.dwdi.network.api.album.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mmi.dwdi.domain.album.model.ImageSize

@Serializable
enum class ImageSizeApiModel {

    @SerialName("medium")
    MEDIUM,

    @SerialName("small")
    SMALL,

    @SerialName("large")
    LARGE,

    @SerialName("extralarge")
    EXTRA_LARGE,

    @SerialName("mega")
    MEGA,

    @SerialName("")
    UNKNOWN,
}

fun ImageSizeApiModel.toDomainModel() = ImageSize.valueOf(this.name)
