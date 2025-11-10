package com.sangu.quoteapplication

import androidx.lifecycle.LiveData

class QuoteRepository(private val quoteDao: QuoteDao) {

    fun getQuotes():LiveData<List<Quote>>{
        return quoteDao.getQuotes()
    }

    suspend fun insertQuote(quote: Quote){
        quoteDao.insertQuote(quote)
    }

    suspend fun updateQuote(quote: Quote){
        quoteDao.updateQuote(quote)
    }

    suspend fun deleteQuote(quoteId: Int){
        quoteDao.deleteQuote(quoteId)
    }
}