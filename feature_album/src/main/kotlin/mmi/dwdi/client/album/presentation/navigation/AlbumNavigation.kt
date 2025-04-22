package mmi.dwdi.client.album.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import kotlinx.serialization.Serializable
import mmi.dwdi.client.album.presentation.screen.albumdetail.AlbumDetailScreen
import mmi.dwdi.client.album.presentation.screen.albumlist.AlbumListScreen
import mmi.dwdi.domain.album.model.Album


fun NavGraphBuilder.albumListScreen(navController: NavController) {
    navigation<AlbumNavGraph>(
        startDestination = AlbumRoute.List
    ) {
        composable<AlbumRoute.List> {
            AlbumListScreen(
                onAlbumSelected = {
                    navController.navigate(
                        it.toDetailsDestinationArgs()
                    )
                }
            )
        }
        composable<AlbumRoute.Detail> {
            AlbumDetailScreen()
        }
    }
}

@Serializable
data object AlbumNavGraph

internal sealed class AlbumRoute {
    @Serializable
    data object List : AlbumRoute()

    @Serializable
    data class Detail(
        val artistName: String,
        val albumName: String,
        val mbId: String?,
    ) : AlbumRoute()
}

internal fun Album.toDetailsDestinationArgs() = AlbumRoute.Detail(
    artistName = this.artist,
    albumName = this.name,
    mbId = this.mbId
)
