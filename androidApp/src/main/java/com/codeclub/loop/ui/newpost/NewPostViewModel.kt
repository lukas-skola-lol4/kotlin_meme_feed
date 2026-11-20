package com.codeclub.loop.ui.newpost

import androidx.lifecycle.ViewModel
import com.codeclub.loop.data.ApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/** Stav formuláře pro nový příspěvek. */
data class NewPostUiState(
    val isPublishing: Boolean = false,
    val errorMessage: String? = null,
)

class NewPostViewModel(
    private val apiClient: ApiClient,
) : ViewModel() {

    private val _uiState = MutableStateFlow(NewPostUiState())
    val uiState: StateFlow<NewPostUiState> = _uiState.asStateFlow()

    /**
     * Odešle nový příspěvek na server.
     * @param onSuccess zavolá se po úspěšném publikování (obrazovka pak přejde na feed).
     */
    fun publish(author: String, imageUrl: String, caption: String, onSuccess: () -> Unit) {
        // TODO(LEKCE 3):
        //   1. Zkontroluj, že author a imageUrl nejsou prázdné (isBlank()) – jinak nastav errorMessage a return.
        //   2. Nastav _uiState.value = NewPostUiState(isPublishing = true)
        //   3. viewModelScope.launch {
        //          try {
        //              apiClient.createPost(CreatePostRequest(author.trim(), imageUrl.trim(), caption.trim()))
        //              _uiState.value = NewPostUiState()
        //              onSuccess()
        //          } catch (e: Exception) {
        //              _uiState.value = NewPostUiState(errorMessage = "Publikování selhalo: ${e.message}")
        //          }
        //      }
        //   (importy: androidx.lifecycle.viewModelScope, kotlinx.coroutines.launch,
        //    com.codeclub.loop.shared.CreatePostRequest)
    }
}
