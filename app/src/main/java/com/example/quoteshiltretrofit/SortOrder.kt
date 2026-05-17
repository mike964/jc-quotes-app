package com.example.quoteshiltretrofit

sealed class SortOrder(val displayName: String) {
    object Shortest : SortOrder("Shortest")
    object Longest : SortOrder("Longest")
    object Author : SortOrder("Author")

    fun getNext(): SortOrder {
        return when (this) {
            is Shortest -> Longest
            is Longest -> Author
            is Author -> Shortest
        }
    }

    fun getPrevious(): SortOrder {
        return when (this) {
            is Shortest -> Author
            is Longest -> Shortest
            is Author -> Longest
        }
    }
}