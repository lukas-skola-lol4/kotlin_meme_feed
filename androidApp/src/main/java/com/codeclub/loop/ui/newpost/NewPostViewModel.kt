package com.codeclub.loop.ui.newpost

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codeclub.loop.data.ApiClient
import com.codeclub.loop.shared.CreatePostRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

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
        if(author.isBlank()) _uiState.value = NewPostUiState(errorMessage = "Vyplňte jméno")
        if(imageUrl.isBlank()) _uiState.value = NewPostUiState(errorMessage = "Vyplňte obrázek")
        _uiState.value = NewPostUiState(isPublishing = true)
        viewModelScope.launch {
            try {
                apiClient.createPost(
                    CreatePostRequest(
                        author.trim(),
                        imageUrl.trim(),
                        caption.trim()
                    )
                )
                _uiState.value = NewPostUiState()
                onSuccess()
            } catch (e: Exception) {
                _uiState.value = NewPostUiState(errorMessage = "Publikování selhalo: ${e.message}")
            }
        }
    }
}
