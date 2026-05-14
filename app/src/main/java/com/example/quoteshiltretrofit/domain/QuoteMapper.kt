package com.example.quoteshiltretrofit.domain;

import com.example.quoteshiltretrofit.AppState
import com.example.quoteshiltretrofit.network.models.NetworkQuote
import javax.inject.Inject

// Convert NetworkQuote to AppState.Quote
class QuoteMapper @Inject constructor() {

    fun buildFrom(networkQuote:NetworkQuote): AppState.Quote {
        return AppState.Quote(
                displayText = networkQuote.q,
                author = networkQuote.a,
                isFavorite = false
        )
    }
}