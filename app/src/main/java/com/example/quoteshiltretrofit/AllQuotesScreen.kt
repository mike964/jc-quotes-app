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
import kotlinx.coroutines.Job

@Composable
fun AllQuotesScreen(
    allQuotesOperation: NetworkOperation<List<AppState.Quote>>,
    onFavoriteClicked: (AppState.Quote) -> Unit,
    viewModel: MainActivityViewModel,
) {

    allQuotesOperation.onLoading {
        LoadingIndicator()
    }.onSuccess {
        AllQuotesDisplay(quotes = it, onFavoriteClicked = onFavoriteClicked , onRefresh = {  viewModel.getAllQuotes() })
    }.onFailure {
        // todo
    }
}


@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun AllQuotesDisplay(
    quotes: List<AppState.Quote>,
    onFavoriteClicked: (AppState.Quote) -> Unit,
    onRefresh: () -> Job,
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

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { onRefresh  }
        ) {
            Text("Refresh")
        }
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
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