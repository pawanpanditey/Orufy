package com.aeroid.orufy.data.repositoryImp

import com.aeroid.orufy.data.local.HistoryDao
import com.aeroid.orufy.data.local.HistoryEntity
import kotlinx.coroutines.flow.Flow

class HistoryRepository(
    private val dao: HistoryDao
) {

    suspend fun insert(url: String) {
        dao.insert(
            HistoryEntity(
                url = url,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    fun getHistory(): Flow<List<HistoryEntity>> =
        dao.getAllHistory()


    suspend fun deleteAll() {
        dao.deleteAll()
    }
}
