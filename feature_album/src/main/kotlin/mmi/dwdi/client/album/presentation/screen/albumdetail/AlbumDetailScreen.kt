package mmi.dwdi.client.album.presentation.screen.albumdetail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ElevatedSuggestionChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import mmi.dwdi.client.album.R
import mmi.dwdi.client.album.presentation.res.Dimen
import mmi.dwdi.client.album.presentation.res.PlaceholderImage
import mmi.dwdi.client.album.presentation.res.ProgressIndicator
import mmi.dwdi.client.album.presentation.screen.albumdetail.AlbumDetailViewModel.UiState
import mmi.dwdi.client.album.presentation.screen.albumdetail.AlbumDetailViewModel.UiState.Content
import mmi.dwdi.client.album.presentation.screen.albumdetail.AlbumDetailViewModel.UiState.Error
import mmi.dwdi.client.album.presentation.screen.albumdetail.AlbumDetailViewModel.UiState.Loading
import mmi.dwdi.client.album.presentation.util.TimeUtil
import mmi.dwdi.domain.album.model.Tag
import mmi.dwdi.domain.album.model.Track

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun AlbumDetailScreen(
    viewModel: AlbumDetailViewModel = hiltViewModel(),
    onTrackClick: (Track, String) -> Unit,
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
                    Text("Album Details", style = MaterialTheme.typography.headlineLarge)
                }
            )
        }
    ) { innerPadding ->
        uiState.let { uiState ->
            when (uiState) {
                Error -> {
                    //TODO: display error content
                }

                Loading -> ProgressIndicator(modifier = Modifier.padding(innerPadding))
                is Content -> PhotoDetails(
                    modifier = Modifier.padding(innerPadding),
                    content = uiState,
                    onClickFavorite = {
                        viewModel.onClickFavorite()
                    },
                    onTrackClick = {
                        onTrackClick(it, uiState.artistName)
                    })
            }
        }
    }
    LaunchedEffect(viewModel) {
        viewModel.onEnter()
    }
}

@Composable
private fun PhotoDetails(
    modifier: Modifier = Modifier,
    content: Content,
    onClickFavorite: () -> Unit,
    onTrackClick: (Track) -> Unit,
) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Dimen.spaceL),

        ) {
        ElevatedCard(
            modifier = Modifier
                .padding(Dimen.spaceM)
                .wrapContentSize()
                .size(320.dp)
                .align(CenterHorizontally),
        ) {
            PlaceholderImage(
                url = content.coverImageUrl,
                contentDescription = stringResource(id = R.string.album_cover_content_description),
                modifier = Modifier
                    .fillMaxWidth(),
            )
        }
        Spacer(modifier = Modifier.height(Dimen.spaceL))
        Row {
            Text(
                modifier = Modifier.weight(1f),
                text = content.albumName,
                style = MaterialTheme.typography.titleLarge
            )
            FavoriteButton(isFavorite = content.isFavorite, onClick = onClickFavorite)
        }
        Text(text = content.artistName, style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(Dimen.spaceL))

        if (content.tags?.isNotEmpty() == true) {
            Tags(content.tags)
            Spacer(modifier = Modifier.height(Dimen.spaceL))
        }

        if (content.tracks?.isNotEmpty() == true) {
            Text(
                text = stringResource(id = R.string.tracks),
                style = MaterialTheme.typography.titleMedium
            )
            Spacer(modifier = Modifier.height(Dimen.spaceS))
            Tracks(content.tracks, onTrackClick)
        }
    }
}

@Composable
private fun Tags(tags: List<Tag>?) {
    FlowRow {
        tags?.forEach {
            ElevatedSuggestionChip(
                label = { Text(it.name) },
                onClick = { },
            )
        }
    }
}

@Composable
internal fun Tracks(tracks: List<Track>?, onTrackClick: (Track) -> Unit) {
    tracks?.forEach {
        Track(
            track = it,
            onTrackClick = { onTrackClick(it) }
        )
    }
}

@Composable
internal fun Track(
    track: Track,
    onTrackClick: () -> Unit,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(Icons.Outlined.Star, null)
        Spacer(modifier = Modifier.width(Dimen.spaceS))

        var text = track.name

        track.duration?.let {
            text += " ${TimeUtil.formatTime(it)}"
        }

        TextButton(
            onClick = onTrackClick
        ) {
            Text(text = text)
        }
    }
}

@Composable
internal fun FavoriteButton(isFavorite: Boolean, onClick: () -> Unit) {
    IconButton(
        onClick = onClick
    ) {
        Icon(
            modifier = Modifier.size(40.dp),
            imageVector = Icons.Filled.Favorite.takeIf { isFavorite }
                ?: Icons.Outlined.FavoriteBorder,
            contentDescription = null,
        )
    }
}
