package mmi.dwdi.database.album.model

import mmi.dwdi.domain.album.model.ImageSize


enum class ImageSizeEntityModel {
    MEDIUM, SMALL, LARGE, EXTRA_LARGE, MEGA
}

internal fun ImageSizeEntityModel.toDomainModel() =
    ImageSize.entries.firstOrNull { it.ordinal == this.ordinal }

internal fun ImageSize.toEntityModel() =
    ImageSizeEntityModel.entries.firstOrNull { it.ordinal == this.ordinal }
