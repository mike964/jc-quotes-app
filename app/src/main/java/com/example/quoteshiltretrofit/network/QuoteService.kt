package com.example.quoteshiltretrofit.network

import com.example.quoteshiltretrofit.network.models.NetworkQuote
import retrofit2.Response
import retrofit2.http.GET

interface QuoteService {

    @GET("today")
    suspend fun getQuoteOfTheDay(): Response<List<NetworkQuote>>

    @GET("quotes")
    suspend fun getAllQuotes(): Response<List<NetworkQuote>>
}