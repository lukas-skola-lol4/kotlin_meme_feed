package com.codeclub.loop.ui.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codeclub.loop.data.ApiClient
import com.codeclub.loop.shared.PostDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

/** Všechny stavy, ve kterých může být obrazovka feedu. */
sealed interface FeedUiState {
    data object Loading : FeedUiState
    data class Success(val posts: List<PostDto>) : FeedUiState
    data class Error(val message: String) : FeedUiState
}

/**
 * ViewModel feedu (UDF – Unidirectional Data Flow):
 *  - UI čte stav z [uiState],
 *  - UI posílá události voláním metod (`loadPosts()`, `onLikeClick()`),
 *  - jen ViewModel mění stav.
 */
class FeedViewModel(
    private val apiClient: ApiClient,
) : ViewModel() {

    private val _uiState = MutableStateFlow<FeedUiState>(FeedUiState.Loading)
    val uiState: StateFlow<FeedUiState> = _uiState.asStateFlow()

    init {
        loadPosts()
    }


    fun loadPosts() {
        viewModelScope.launch {
            _uiState.value = FeedUiState.Loading
            try {
                val posts = apiClient.getPosts()
                _uiState.value = FeedUiState.Success(posts)
            }
            catch(e: CancellationException){
                throw e
            }
            catch(e: Exception){
                _uiState.value = FeedUiState.Error("Nepodařilo se načíst memy: ${e.message}")
            }

        }
    }

    fun onLikeClick(postId: Int) {
        // TODO(LEKCE 3): Lajkování („optimistic update“):
        //   1. Okamžitě zvyš likes u příspěvku v aktuálním stavu, aby UI reagovalo hned:
        val current = _uiState.value as? FeedUiState.Success ?: return
        _uiState.value = current.copy(
            posts = current.posts.map { if (it.id == postId) it.copy(likes = it.likes + 1) else it }
        )
        viewModelScope.launch { apiClient.likePost(postId) }

        //   2. V viewModelScope.launch { … } zavolej apiClient.likePost(postId).
        //   3. (Volitelně) Když server selže, vrať počet lajků zpět.
    }
}
