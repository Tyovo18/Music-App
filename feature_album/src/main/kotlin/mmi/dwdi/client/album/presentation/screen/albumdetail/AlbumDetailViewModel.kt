package mmi.dwdi.client.album.presentation.screen.albumdetail

import androidx.compose.runtime.Immutable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mmi.dwdi.client.album.domain.usecase.GetAlbumUseCase
import mmi.dwdi.client.album.domain.usecase.SetAlbumFavoriteUseCase
import mmi.dwdi.client.album.presentation.navigation.AlbumRoute
import mmi.dwdi.domain.album.model.Tag
import mmi.dwdi.domain.album.model.Track
import javax.inject.Inject

@HiltViewModel
internal class AlbumDetailViewModel @Inject constructor(
    private val getAlbumUseCase: GetAlbumUseCase,
    private val setAlbumFavoriteUseCase: SetAlbumFavoriteUseCase,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val _uiStateFlow = MutableStateFlow<UiState>(UiState.Loading)
    val uiStateFlow = _uiStateFlow.asStateFlow()

    private val args = savedStateHandle.toRoute<AlbumRoute.Detail>()

    init {
        onEnter()
    }

    fun onEnter() {
        getAlbum(args)
    }

    private fun getAlbum(args: AlbumRoute.Detail) {
        viewModelScope.launch {
            getAlbumUseCase(args.artistName, args.albumName, args.mbId, fav = false)
                .onSuccess { album ->
                    _uiStateFlow.value = UiState.Content(
                        artistName = album.artist,
                        albumName = album.name,
                        coverImageUrl = album.getDefaultImageUrl() ?: "",
                        tracks = album.tracks,
                        tags = album.tags,
                        isFavorite = album.fav,
                    )
                }.onFailure {
                    _uiStateFlow.value = UiState.Error
                }
        }
    }

    fun onClickFavorite() {
        viewModelScope.launch {
            val uiState = _uiStateFlow.value as? UiState.Content ?: return@launch
            val isFavorite = !uiState.isFavorite
            setAlbumFavoriteUseCase(
                artistName = args.artistName,
                albumName = args.albumName,
                mbId = args.mbId,
                fav = isFavorite,
            )
            _uiStateFlow.value = uiState.copy(
                isFavorite = isFavorite,
            )
        }
    }

    @Immutable
    internal sealed interface UiState {
        data class Content(
            val albumName: String = "",
            val artistName: String = "",
            val coverImageUrl: String = "",
            val tracks: List<Track>? = emptyList(),
            val tags: List<Tag>? = emptyList(),
            val isFavorite: Boolean,
        ) : UiState

        data object Loading : UiState
        data object Error : UiState
    }
}
