package com.codeclub.loop.ui.feed

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.codeclub.loop.data.MockData
import com.codeclub.loop.shared.PostDto
import com.codeclub.loop.ui.theme.LoopTheme

import coil3.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import com.codeclub.loop.ui.theme.likeRed

@Composable
fun PostCard(
    post: PostDto,
    onLikeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(12.dp))
            {
                AsyncImage(
                    model = post.avatarUrl,
                    contentDescription = "Avatar ${post.author}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(40.dp).clip(CircleShape),
                )
                Spacer(Modifier.width(12.dp))
                Text(post.author, style = MaterialTheme.typography.titleSmall)
            }

            AsyncImage(
                model = post.imageUrl,
                contentDescription = post.caption,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth().aspectRatio(1f),
            )
            IconButton(onClick = onLikeClick) {
                Icon(Icons.Filled.Favorite, contentDescription = "Líbí se mi", tint = likeRed)
            }
            Text("${post.likes} lajků", style = MaterialTheme.typography.labelLarge)

            Text(post.caption, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PostCardPreview() {
    LoopTheme {
        PostCard(post = MockData.samplePosts[1], onLikeClick = {})
    }
}
