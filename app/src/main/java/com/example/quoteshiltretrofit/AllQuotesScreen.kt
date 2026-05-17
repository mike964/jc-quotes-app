package com.example.quoteshiltretrofit

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.quoteshiltretrofit.network.NetworkOperation

@Composable
fun AllQuotesScreen(
    allQuotesOperation: NetworkOperation<List<AppState.Quote>>,
    onFavoriteClicked: (AppState.Quote) -> Unit,
    viewModel: MainActivityViewModel,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { viewModel.getAllQuotes() }
        ) {
            Text("Refresh")
        }
    }


    allQuotesOperation.onLoading {
        LoadingIndicator()
    }.onSuccess {
        AllQuotesDisplay(quotes = it, onFavoriteClicked = onFavoriteClicked)
    }.onFailure {
        // todo
    }
}


@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun AllQuotesDisplay(
    quotes: List<AppState.Quote>,
    onFavoriteClicked: (AppState.Quote) -> Unit,
) {
    var currentSortOrder by remember { mutableStateOf<SortOrder>(SortOrder.Shortest) }
    val sortedQuotes by remember {
        derivedStateOf {
            when (currentSortOrder) {
                SortOrder.Author -> quotes.sortedBy { it.author }
                SortOrder.Longest -> quotes.sortedByDescending { it.displayText.length }
                SortOrder.Shortest -> quotes.sortedBy { it.displayText.length }
            }
        }
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 48.dp)
    ) {
        item {
            SortComponent(
                sortOrder = currentSortOrder,
                onNext = { currentSortOrder = currentSortOrder.getNext() },
                onPrevious = { currentSortOrder = currentSortOrder.getPrevious() }
            )
        }

        items(items = sortedQuotes, key = { it.hashCode() }) {
            QuoteListItem(
                quote = it,
                onFavoriteClicked = { onFavoriteClicked(it) },
                modifier = Modifier.animateItem()
            )
        }
    }
}