package mmi.dwdi.client.album.presentation.screen.albumlist

import androidx.compose.runtime.Immutable
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import mmi.dwdi.client.album.domain.usecase.GetAlbumListUseCase
import mmi.dwdi.domain.album.model.Album
import javax.inject.Inject

@HiltViewModel
internal class AlbumListViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val getAlbumListUseCase: GetAlbumListUseCase,
) : ViewModel() {

    private val _uiStateFlow = MutableStateFlow<UiState>(UiState.Loading)
    val uiStateFlow = _uiStateFlow.asStateFlow()

    companion object {
        const val DEFAULT_QUERY_NAME = "Bob Marley"
        private const val SAVED_QUERY_KEY = "query"
    }

    init {
        onEnter()
    }

    fun onEnter(query: String? = savedStateHandle[SAVED_QUERY_KEY] ?: DEFAULT_QUERY_NAME) {
        getAlbumList(query)
    }

    private var job: Job? = null

    private fun getAlbumList(query: String?) {
        job?.also {
            it.cancel()
            job = null
        }

        savedStateHandle[SAVED_QUERY_KEY] = query

        job = viewModelScope.launch {
            getAlbumListUseCase(query).onSuccess { albums ->
                if (albums.isEmpty()) {
                    _uiStateFlow.value = UiState.Error
                } else {
                    _uiStateFlow.value = UiState.Content(albums)
                }
            }.onFailure {
                _uiStateFlow.value = UiState.Error
            }
        }
    }

    @Immutable
    internal sealed interface UiState {
        data class Content(val albums: List<Album>) : UiState
        data object Loading : UiState
        data object Error : UiState
    }
}
