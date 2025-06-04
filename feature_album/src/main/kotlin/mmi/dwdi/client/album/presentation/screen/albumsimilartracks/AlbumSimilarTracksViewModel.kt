package mmi.dwdi.client.album.presentation.screen.albumsimilartracks

import androidx.compose.runtime.Immutable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mmi.dwdi.client.album.presentation.navigation.AlbumRoute
import mmi.dwdi.domain.album.model.Track
import javax.inject.Inject

@HiltViewModel
internal class AlbumSimilarTracksViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    // TODO: Ajouter le usecase pour récupérer les morceaux similaires
) : ViewModel() {

    private val _uiStateFlow = MutableStateFlow<UiState>(UiState.Loading)
    val uiStateFlow = _uiStateFlow.asStateFlow()

    private val args = savedStateHandle.toRoute<AlbumRoute.SimilarTracks>()

    init {
        onEnter()
    }

    fun onEnter() {
        getSimilarTracks(args.trackName)
    }

    private fun getSimilarTracks(query: String?) {
        viewModelScope.launch {
            /* TODO: appeler le usecase des morceaux similaires içi
                et mettre à jour le uiState :
                _uiStateFlow.value = UiState.Content(tracks)
             */
        }
    }

    @Immutable
    internal sealed interface UiState {
        data class Content(val tracks: List<Track>) : UiState
        data object Loading : UiState
        data object Error : UiState
    }
}
