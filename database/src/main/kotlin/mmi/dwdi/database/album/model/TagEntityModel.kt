package mmi.dwdi.database.album.model

import kotlinx.serialization.Serializable
import mmi.dwdi.domain.album.model.Tag

@Serializable
data class TagEntityModel(
    val name: String,
)

internal fun TagEntityModel.toDomainModel() = Tag(
    name = this.name,
)


internal fun Tag.toEntityModel() = TagEntityModel(
    name = this.name,
)
