package com.codeclub.loop.ui.newpost

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.codeclub.loop.AppContainer

@Composable
fun NewPostScreen(
    onPostPublished: () -> Unit,
    viewModel: NewPostViewModel = viewModel { NewPostViewModel(AppContainer.apiClient) },
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Stav formuláře – rememberSaveable přežije i otočení displeje.
    var imageUrl by rememberSaveable { mutableStateOf("") }
    var author by rememberSaveable { mutableStateOf("") }
    var caption by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Nový meme", style = MaterialTheme.typography.headlineSmall)

        // TODO(LEKCE 3): Postav formulář. Každé pole je OutlinedTextField:
        //
        //   OutlinedTextField(
        //       value = imageUrl,
        //       onValueChange = { imageUrl = it },
        //       label = { Text("URL obrázku") },
        //       singleLine = true,
        //       modifier = Modifier.fillMaxWidth(),
        //   )
        //
        //   • stejně udělej pole „Přezdívka“ (author) a „Popisek“ (caption, minLines = 3)
        //
        //   • NÁHLED OBRÁZKU – zobraz, jen když imageUrl není prázdné:
        //       if (imageUrl.isNotBlank()) {
        //           AsyncImage(
        //               model = imageUrl,
        //               contentDescription = "Náhled",
        //               contentScale = ContentScale.Crop,
        //               modifier = Modifier.fillMaxWidth().aspectRatio(1f).clip(MaterialTheme.shapes.medium),
        //           )
        //       }
        //
        //   • CHYBA – uiState.errorMessage?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        //
        //   • TLAČÍTKO „Publikovat“:
        //       Button(
        //           onClick = { viewModel.publish(author, imageUrl, caption, onSuccess = onPostPublished) },
        //           enabled = !uiState.isPublishing,
        //           modifier = Modifier.fillMaxWidth(),
        //       ) {
        //           if (uiState.isPublishing) CircularProgressIndicator(Modifier.size(20.dp)) else Text("Publikovat")
        //       }
        //
        //   Tip na URL obrázku pro testování: https://picsum.photos/seed/cokoliv/1080/1080

        Text(
            text = "🚧 Tady bude formulář – viz TODO(LEKCE 3) v NewPostScreen.kt",
            style = MaterialTheme.typography.bodyMedium,
        )

        // TODO(BONUS): Vlastní fotky místo URL (viz BONUS_CHALLENGES.md, výzva 1).
        //   val scope = rememberCoroutineScope()
        //   var isUploading by remember { mutableStateOf(false) }
        //   val onBytes: (ByteArray) -> Unit = { bytes ->
        //       scope.launch {
        //           isUploading = true
        //           try {
        //               imageUrl = AppContainer.apiClient.uploadImage(bytes)  // URL rovnou vyplní pole
        //           } catch (e: Exception) {
        //               // TODO: zobraz chybu (Toast / Text)
        //           } finally {
        //               isUploading = false
        //           }
        //       }
        //   }
        //   val pickFromGallery = rememberGalleryPicker(onImagePicked = onBytes)
        //   val takePhoto = rememberCameraLauncher(onPhotoTaken = onBytes)
        //
        //   Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        //       OutlinedButton(onClick = takePhoto) { Text("📷 Vyfotit") }
        //       OutlinedButton(onClick = pickFromGallery) { Text("🖼️ Vybrat z galerie") }
        //   }
        //   (importy: com.codeclub.loop.extras.rememberGalleryPicker, com.codeclub.loop.extras.rememberCameraLauncher)
    }
}
