package com.example.quoteshiltretrofit.network

import com.example.quoteshiltretrofit.AppState
import com.example.quoteshiltretrofit.network.models.NetworkQuote
import com.example.quoteshiltretrofit.domain.QuoteMapper
import javax.inject.Inject

class QuoteRepository @Inject constructor(
    private val quoteService: QuoteService,
    private val quoteMapper: QuoteMapper
) {

    suspend fun getQuoteOfTheDay(): AppState.Quote? {
        val networkQuote: NetworkQuote? = quoteService.getQuoteOfTheDay().body()?.firstOrNull()
        return networkQuote?.let { quoteMapper.buildFrom(it) }
    }
}