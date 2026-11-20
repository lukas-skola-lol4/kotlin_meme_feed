package com.codeclub.loop.ui.feed

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.codeclub.loop.data.MockData
import com.codeclub.loop.shared.PostDto
import com.codeclub.loop.ui.theme.LoopTheme

/**
 * Jeden příspěvek ve feedu.
 *
 * TODO(LEKCE 2): Postav kartu jako na Instagramu. Doporučená struktura:
 *
 *   Card(modifier = Modifier.fillMaxWidth()) {
 *     Column {
 *       // 1) HLAVIČKA – Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(12.dp))
 *       //    • Kruhový avatar:
 *       //        AsyncImage(
 *       //            model = post.avatarUrl,
 *       //            contentDescription = "Avatar ${post.author}",
 *       //            contentScale = ContentScale.Crop,
 *       //            modifier = Modifier.size(40.dp).clip(CircleShape),
 *       //        )
 *       //    • Spacer(Modifier.width(12.dp))
 *       //    • Přezdívka: Text(post.author, style = MaterialTheme.typography.titleSmall)
 *
 *       // 2) OBRÁZEK – čtvercový, přes celou šířku:
 *       //        AsyncImage(
 *       //            model = post.imageUrl,
 *       //            contentDescription = post.caption,
 *       //            contentScale = ContentScale.Crop,
 *       //            modifier = Modifier.fillMaxWidth().aspectRatio(1f),
 *       //        )
 *
 *       // 3) LIŠTA S LAJKEM – Row(verticalAlignment = Alignment.CenterVertically)
 *       //    • IconButton(onClick = onLikeClick) {
 *       //          Icon(Icons.Filled.Favorite, contentDescription = "Líbí se mi", tint = likeRed)
 *       //      }
 *       //    • Text("${post.likes} lajků", style = MaterialTheme.typography.labelLarge)
 *
 *       // 4) POPISEK – Text(post.caption, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
 *     }
 *   }
 *
 * Importy, které budeš potřebovat: coil3.compose.AsyncImage, androidx.compose.ui.layout.ContentScale,
 * androidx.compose.ui.draw.clip, androidx.compose.foundation.shape.CircleShape,
 * androidx.compose.material.icons.Icons, androidx.compose.material.icons.filled.Favorite,
 * com.codeclub.loop.ui.theme.likeRed
 * (Android Studio je doplní samo přes Alt+Enter / Option+Enter.)
 *
 * Výsledek průběžně kontroluj v náhledu (Preview) vpravo – nemusíš pokaždé spouštět emulátor.
 */
@Composable
fun PostCard(
    post: PostDto,
    onLikeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Dočasná verze, aby šla aplikace hned spustit. Celou ji nahraď podle návodu výše.
    Card(modifier = modifier.fillMaxWidth()) {
        Text(
            text = post.caption,
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun PostCardPreview() {
    LoopTheme {
        PostCard(post = MockData.samplePosts.first(), onLikeClick = {})
    }
}
