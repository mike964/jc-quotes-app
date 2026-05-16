package com.example.quoteshiltretrofit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quoteshiltretrofit.AppState.Navigation.Page
import com.example.quoteshiltretrofit.network.NetworkOperation
import com.example.quoteshiltretrofit.network.QuoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainActivityViewModel @Inject constructor(
    private val quoteRepository: QuoteRepository,
) : ViewModel() {

    private val _appState = MutableStateFlow(AppState.initial())
    val appState: StateFlow<AppState> = _appState.asStateFlow()

    fun selectPage(page: AppState.Navigation.Page) {
        _appState.update {
            return@update it.copy(
                navigation = it.navigation.copy(
                    selectedPage = page
                )
            )
        }
    }

    // Fetch data from the repository
    fun getQuoteOfTheDay() = viewModelScope.launch {
        _appState.update { return@update it.copy(quoteOfTheDay = NetworkOperation.Loading()) }
        _appState.update { return@update it.copy(quoteOfTheDay = quoteRepository.getQuoteOfTheDay()) }
    }

    fun fetchAllQuotes() = viewModelScope.launch {
        _appState.update { return@update it.copy(allQuotes = NetworkOperation.Loading()) }
        delay(2500)
        _appState.update { return@update it.copy(allQuotes = quoteRepository.getAllQuotes()) }
    }
}