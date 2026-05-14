package com.example.quoteshiltretrofit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quoteshiltretrofit.AppState.Navigation.Page
import com.example.quoteshiltretrofit.network.QuoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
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
        val quote = quoteRepository.getQuoteOfTheDay()
        Log.d("MainActivityViewModel", "quote: $quote")
        // quote: Quote(displayText=You play the hand you're dealt. I think the game's worthwhile.
        //  , author=Christopher Reeve, isFavorite=false)
    }
}