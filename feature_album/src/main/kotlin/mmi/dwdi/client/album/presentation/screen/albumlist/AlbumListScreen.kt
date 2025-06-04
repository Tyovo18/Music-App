package mmi.dwdi.client.album.presentation.screen.albumlist

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mmi.dwdi.client.album.R
import mmi.dwdi.client.album.presentation.res.Dimen
import mmi.dwdi.client.album.presentation.res.PlaceholderImage
import mmi.dwdi.client.album.presentation.res.ProgressIndicator
import mmi.dwdi.client.album.presentation.screen.albumlist.AlbumListViewModel.UiState
import mmi.dwdi.client.album.presentation.screen.albumlist.AlbumListViewModel.UiState.Content
import mmi.dwdi.client.album.presentation.screen.albumlist.AlbumListViewModel.UiState.Error
import mmi.dwdi.client.album.presentation.screen.albumlist.AlbumListViewModel.UiState.Loading
import mmi.dwdi.domain.album.model.Album

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AlbumListScreen(
    viewModel: AlbumListViewModel = hiltViewModel(),
    onAlbumSelected: (Album) -> Unit = {},
) {
    val uiState: UiState by viewModel.uiStateFlow.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
                title = {
                    Text("Album List", style = MaterialTheme.typography.headlineLarge)
                }
            )
        }
    ) { innerPadding ->
        uiState.let {
            when (it) {
                Error -> {
                    //TODO: display error content
                }

                Loading -> ProgressIndicator(Modifier.padding(innerPadding))
                is Content -> PhotoGrid(
                    modifier = Modifier.padding(innerPadding),
                    albums = it.albums,
                    onAlbumSelected = onAlbumSelected,
                )
            }
        }
    }
    LaunchedEffect(viewModel) {
        viewModel.onEnter()
    }
}

@Composable
private fun PhotoGrid(
    modifier: Modifier = Modifier,
    albums: List<Album>,
    onAlbumSelected: (Album) -> Unit,
) {
    LazyVerticalGrid(
        modifier = modifier,
        columns = GridCells.Adaptive(Dimen.imageSize),
        contentPadding = PaddingValues(Dimen.screenContentPadding),
    ) {
        items(items = albums, key = { it.id }) { album ->
            ElevatedCard(
                modifier = Modifier
                    .padding(Dimen.spaceS)
                    .wrapContentSize(),
                onClick = { onAlbumSelected(album) },
            ) {
                PlaceholderImage(
                    url = album.getDefaultImageUrl(),
                    contentDescription = stringResource(id = R.string.album_cover_content_description),
                    modifier = Modifier.size(Dimen.imageSize)
                )
            }
        }
    }
}
