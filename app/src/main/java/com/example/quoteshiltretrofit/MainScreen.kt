package com.example.quoteshiltretrofit


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.quoteshiltretrofit.navigation.HeaderNavigation 

@Composable
fun MainScreen(
//    lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current,
    viewModel: MainActivityViewModel = viewModel(),
    modifier: Modifier
) {
    val lifecycleOwner: LifecycleOwner = LocalLifecycleOwner.current
    val appState by viewModel.appState.collectAsStateWithLifecycle()

    PerformOnLifecycle(
        lifecycleOwner = lifecycleOwner,
        onStart = {
            viewModel.getQuoteOfTheDay()
            viewModel.getAllQuotes()
 },
        onResume = { /* Do something here */ }
    )

//    viewModel.getQuoteOfTheDay()


    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(color = MaterialTheme.colorScheme.background)
    ) {
        Column(
//            modifier = Modifier.fillMaxSize()
        ) {
            HeaderNavigation(
                navigation = appState.navigation,
                onClick = { viewModel.selectPage(it) }
            )

            // Page content
            val selectedPage = appState.navigation.selectedPage
            when (selectedPage.title) {
                "All quotes" -> {
                    AllQuotesScreen(
                        allQuotesOperation = appState.allQuotes,
                        onFavoriteClicked = {
                            // todo handle onClick
                        },
                        viewModel = viewModel
                    )
                }
                "Daily quote" -> DailyQuoteScreen(
                    networkOperation = appState.quoteOfTheDay,
                    onFavoriteClicked = {
                        // todo handle onClick
                    },
                    onRefresh = { viewModel.getQuoteOfTheDay() }
                )
                "Favorites" -> {
                    TempContent(selectedPage.color)
                    TempContent(selectedPage.color)
                    TempContent(selectedPage.color)
                }
            }
        }


    }
}

@Composable
private fun TempContent(itemColor: Color) {
    Box(
        modifier = Modifier
            .padding(all = 32.dp)
            .height(16.dp)
            .fillMaxWidth()
            .background(
                color = itemColor,
                shape = MaterialTheme.shapes.medium
            )
    )
}