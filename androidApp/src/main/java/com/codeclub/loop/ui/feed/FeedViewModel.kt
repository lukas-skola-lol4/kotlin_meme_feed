package com.codeclub.loop.ui.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codeclub.loop.data.ApiClient
import com.codeclub.loop.shared.PostDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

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
            // TODO(LEKCE 2): Udělej načítání odolné proti chybám sítě:
            //   1. Na začátku nastav _uiState.value = FeedUiState.Loading
            //   2. Volání apiClient.getPosts() obal do try { … } catch (e: Exception) { … }
            //   3. V catch nastav FeedUiState.Error("Nepodařilo se načíst memy: ${e.message}")
            //   Pozor: CancellationException v catch znovu vyhoď (throw e), jinak rozbiješ korutiny.
            val posts = apiClient.getPosts()
            _uiState.value = FeedUiState.Success(posts)
        }
    }

    fun onLikeClick(postId: Int) {
        // TODO(LEKCE 3): Lajkování („optimistic update“):
        //   1. Okamžitě zvyš likes u příspěvku v aktuálním stavu, aby UI reagovalo hned:
        //        val current = _uiState.value as? FeedUiState.Success ?: return
        //        _uiState.value = current.copy(
        //            posts = current.posts.map { if (it.id == postId) it.copy(likes = it.likes + 1) else it }
        //        )
        //   2. V viewModelScope.launch { … } zavolej apiClient.likePost(postId).
        //   3. (Volitelně) Když server selže, vrať počet lajků zpět.
    }
}
