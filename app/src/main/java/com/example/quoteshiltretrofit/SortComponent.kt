package com.example.quoteshiltretrofit

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.ArrowForward
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.quoteshiltretrofit.ui.theme.Teal

@Composable
fun SortComponent(sortOrder: SortOrder, onNext: () -> Unit, onPrevious: () -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        Box(
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 4.dp)
                .border(
                    width = 1.dp,
                    color = Teal,
                    shape = MaterialTheme.shapes.large
                )
                .fillMaxHeight()
                .aspectRatio(1f)
                .clip(shape = MaterialTheme.shapes.large)
                .clickable { onPrevious() }
        ) {
            Icon(
                imageVector = Icons.Rounded.ArrowBack,
                contentDescription = "Back",
                tint = Teal,
                modifier = Modifier.align(Alignment.Center)
            )
        }
        Text(
            text = "Sort order: ${sortOrder.displayName}",
            color = Teal,
            modifier = Modifier
                .border(width = 1.dp, color = Teal, shape = MaterialTheme.shapes.large)
                .padding(horizontal = 32.dp, vertical = 12.dp)
        )
        Box(
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 4.dp)
                .border(
                    width = 1.dp,
                    color = Teal,
                    shape = MaterialTheme.shapes.large
                )
                .fillMaxHeight()
                .aspectRatio(1f)
                .clip(shape = MaterialTheme.shapes.large)
                .clickable { onNext() }
        ) {
            Icon(
                imageVector = Icons.Rounded.ArrowForward,
                contentDescription = "Forward",
                tint = Teal,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}