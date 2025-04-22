package mmi.dwdi.client.presentation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import mmi.dwdi.client.album.presentation.navigation.AlbumNavGraph
import mmi.dwdi.client.album.presentation.navigation.albumListScreen

@Composable
fun MainNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = AlbumNavGraph,
        modifier = modifier,
    ) {
        albumListScreen(navController)
    }
}
