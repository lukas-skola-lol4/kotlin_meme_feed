package com.codeclub.loop.ui.feed

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codeclub.loop.AppContainer

@Composable
fun FeedScreen(
    viewModel: FeedViewModel = viewModel { FeedViewModel(AppContainer.apiClient) },
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // TODO(BONUS): Pull-to-Refresh – obal celý `when` do:
    //   PullToRefreshBox(
    //       isRefreshing = uiState is FeedUiState.Loading,
    //       onRefresh = viewModel::loadPosts,
    //   ) { … }
    //   (import androidx.compose.material3.pulltorefresh.PullToRefreshBox, vyžaduje @OptIn(ExperimentalMaterial3Api::class))

    when (val state = uiState) {
        FeedUiState.Loading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }

        is FeedUiState.Error -> {
            ErrorContent(message = state.message, onRetry = viewModel::loadPosts)
        }

        is FeedUiState.Success -> {
            // TODO(LEKCE 2): Nahraď tento dočasný Column za LazyColumn:
            //   LazyColumn(
            //       modifier = Modifier.fillMaxSize(),
            //       contentPadding = PaddingValues(vertical = 8.dp),
            //       verticalArrangement = Arrangement.spacedBy(8.dp),
            //   ) {
            //       items(items = state.posts, key = { it.id }) { post ->
            //           PostCard(post = post, onLikeClick = { viewModel.onLikeClick(post.id) })
            //       }
            //   }
            //   Proč? LazyColumn vykresluje jen to, co je vidět na displeji → zvládne i 10 000 memů.
            //   Column s verticalScroll vykreslí VŠECHNO najednou.
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                state.posts.forEach { post ->
                    PostCard(post = post, onLikeClick = { viewModel.onLikeClick(post.id) })
                }
            }
        }
    }
}

@Composable
private fun ErrorContent(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
        )
        Button(onClick = onRetry, modifier = Modifier.padding(top = 16.dp)) {
            Text("Zkusit znovu")
        }
    }
}
