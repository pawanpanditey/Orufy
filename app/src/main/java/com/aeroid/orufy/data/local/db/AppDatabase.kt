package com.aeroid.orufy.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.aeroid.orufy.data.local.HistoryDao
import com.aeroid.orufy.data.local.HistoryEntity

@Database(
    entities = [HistoryEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun historyDao(): HistoryDao
}