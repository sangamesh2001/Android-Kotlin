package com.sangu.quoteapplication

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.sangu.quoteapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var activityMainBinding: ActivityMainBinding
    private lateinit var quoteViewModel: QuoteViewModel
    private lateinit var quoteRepository: QuoteRepository
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        activityMainBinding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        val quoteDao = QuoteDatabase.getInstance(applicationContext).getDao()
        quoteRepository = QuoteRepository(quoteDao)
        quoteViewModel = ViewModelProvider(
            this,
            QuoteViewModelFactory(quoteRepository)
        )[QuoteViewModel::class.java]

        quoteViewModel.getQuotes().observe(this) { quotes ->
            if (!quotes.isNullOrEmpty()) {
                val allQuotesText = buildString {
                    for (quote in quotes) {
                        append("${quote.id}. ${quote.quote} — ${quote.author}\n\n")
                    }
                }
                activityMainBinding.quoteDescription.text = allQuotesText
            } else {
                activityMainBinding.quoteDescription.text = "No quotes found!"
            }
        }
    }
}