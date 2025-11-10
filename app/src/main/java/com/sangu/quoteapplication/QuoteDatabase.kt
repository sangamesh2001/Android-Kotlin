package com.sangu.quoteapplication

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Quote::class], version = 1, exportSchema = false)
abstract class QuoteDatabase : RoomDatabase() {

    abstract fun getDao(): QuoteDao

    companion object {
        private var INSTANCE: QuoteDatabase? = null
        fun getInstance(context: Context): QuoteDatabase {
            if (INSTANCE == null) {
                synchronized(this) {
                    INSTANCE = Room.databaseBuilder(context, QuoteDatabase::class.java, "quotes.db")
                        .createFromAsset("quotes.db")
                        .fallbackToDestructiveMigration().build()
                }
            }
            return INSTANCE!!
        }
    }

}