package mmi.dwdi.client.album.presentation.screen.albumsimilartracks

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mmi.dwdi.client.album.presentation.res.Dimen
import mmi.dwdi.client.album.presentation.res.ProgressIndicator
import mmi.dwdi.client.album.presentation.screen.albumsimilartracks.AlbumSimilarTracksViewModel.UiState
import mmi.dwdi.client.album.presentation.screen.albumsimilartracks.AlbumSimilarTracksViewModel.UiState.Content
import mmi.dwdi.client.album.presentation.screen.albumsimilartracks.AlbumSimilarTracksViewModel.UiState.Error
import mmi.dwdi.client.album.presentation.screen.albumsimilartracks.AlbumSimilarTracksViewModel.UiState.Loading
import mmi.dwdi.client.album.presentation.util.TimeUtil
import mmi.dwdi.domain.album.model.Track
import mmi.dwdi.domain.album.model.artistName

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AlbumSimilarTracksScreen(
    viewModel: AlbumSimilarTracksViewModel = hiltViewModel(),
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
                    Text("Similar Tracks", style = MaterialTheme.typography.headlineSmall)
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
                is Content -> TrackGrid(
                    modifier = Modifier.padding(innerPadding),
                    tracks = it.tracks,
                )
            }
        }
    }
    LaunchedEffect(viewModel) {
        viewModel.onEnter()
    }
}

@Composable
private fun TrackGrid(
    modifier: Modifier = Modifier,
    tracks: List<Track>,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(Dimen.screenContentPadding),
    ) {
        items(items = tracks) {
            Track(it)
        }
    }
}

@Composable
internal fun Track(track: Track) {
    Row(
        verticalAlignment = Alignment.Top,
    ) {
        Icon(Icons.Outlined.Star, null)
        Spacer(modifier = Modifier.width(Dimen.spaceS))

        var trackName = track.name

        track.duration?.let {
            trackName += " ${TimeUtil.formatTime(it)}"
        }

        Column(
            modifier = Modifier.padding(bottom = Dimen.spaceM)
        ) {
            Text(text = trackName)
            Text(text = track.artistName())
        }
    }
}
