package com.example.quoteshiltretrofit

import android.widget.Button
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.quoteshiltretrofit.network.NetworkOperation
import com.example.quoteshiltretrofit.network.QuoteRepository

@Composable
fun AllQuotesScreen(
    allQuotesOperation: NetworkOperation<List<AppState.Quote>>,
    onFavoriteClicked: (AppState.Quote) -> Unit,
    viewModel : MainActivityViewModel
) {
    Button(
        onClick = {
             viewModel.getAllQuotes()
        }
    ){
        Text("Refresh")
    }

    allQuotesOperation.onLoading {
        LoadingIndicator()
    }.onSuccess {
        AllQuotesDisplay(quotes = it, onFavoriteClicked = onFavoriteClicked)
    }.onFailure {
        // todo
    }
}


@Composable
private fun AllQuotesDisplay(
    quotes: List<AppState.Quote>,
    onFavoriteClicked: (AppState.Quote) -> Unit
) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 48.dp)
    ) {
        items(items = quotes, key = { it.hashCode() }) {
             QuoteListItem(
                quote = it,
                onFavoriteClicked = { onFavoriteClicked(it) }
            )
        }
    }
}