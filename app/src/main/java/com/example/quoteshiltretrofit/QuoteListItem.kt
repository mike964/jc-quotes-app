package com.example.quoteshiltretrofit
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quoteshiltretrofit.ui.theme.DarkPurple
import com.example.quoteshiltretrofit.ui.theme.Pink
import kotlin.random.Random

@Composable
fun QuoteListItem(
    quote: AppState.Quote,
    onFavoriteClicked: () -> Unit,
    modifier: Modifier
) {
    Column(
        modifier = modifier
            .background(color = MaterialTheme.colorScheme.secondary, shape = MaterialTheme.shapes.large)
            .clip(MaterialTheme.shapes.large)
    ) {
        Text(
            text = quote.displayText,
            modifier = Modifier.padding(16.dp),
            color = Color.White,
            fontSize = 22.sp
        )
        Row(
            modifier = Modifier
                .background(generateRandomColor())
                .padding(top = 4.dp, bottom = 4.dp, start = 8.dp, end = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (quote.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = "Favorite Icon",
                tint = Color.Black,
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .clickable { onFavoriteClicked() }
                    .padding(8.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = quote.author,
                color = Color.Black,
                fontSize = 20.sp
            )
        }
    }
}

@Preview
@Composable
private fun SingleQuoteListItemPreview() {
    val quote = AppState.Quote(
        displayText = "Always focus on the front windshield and not the rear view mirror.",
        author = "Colin Powell",
        isFavorite = false
    )
    Column {
      QuoteListItem(
            quote = quote,
            onFavoriteClicked = { },
            modifier = Modifier.padding(16.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        QuoteListItem(
            quote = quote.copy(isFavorite = true),
            onFavoriteClicked = { },
            modifier = Modifier.padding(16.dp)
        )
    }
}

fun generateRandomColor(): Color {
    return Color(
        red = Random.nextInt(256),
        green = Random.nextInt(256),
        blue = Random.nextInt(256),
        alpha = 255 // Optional: Fully opaque
    )
}