package com.sangu.quoteapplication

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class QuoteViewModel(val quoteRepository: QuoteRepository) : ViewModel() {

    fun getQuotes(): LiveData<List<Quote>> {
        return quoteRepository.getQuotes()
    }

    fun insertQuote(quote: Quote) {
        viewModelScope.launch(Dispatchers.IO) {
            quoteRepository.insertQuote(quote)
        }
    }

    fun updateQuote(quote: Quote){
        viewModelScope.launch {
            quoteRepository.updateQuote(quote)
        }
    }

    fun deleteQuote(quoteId: Int){
        viewModelScope.launch {
            quoteRepository.deleteQuote(quoteId)
        }
    }
}