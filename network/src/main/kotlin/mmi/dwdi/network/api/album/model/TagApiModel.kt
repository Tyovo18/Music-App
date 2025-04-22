package mmi.dwdi.network.api.album.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import mmi.dwdi.domain.album.model.Tag

@Serializable
data class TagApiModel(
    @SerialName("name") val name: String,
)

fun TagApiModel.toDomainModel() = Tag(
    name = this.name,
)
