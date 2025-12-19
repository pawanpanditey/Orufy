package com.aeroid.orufy.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aeroid.orufy.data.local.HistoryEntity
import com.aeroid.orufy.data.repositoryImp.HistoryRepository
import com.aeroid.orufy.domain.model.UrlData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppViewModel(
    private val repository: HistoryRepository
): ViewModel() {

    val historyList =
        repository.getHistory().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            emptyList()
        )

    fun saveUrl(url: String) {
        viewModelScope.launch {
            repository.insert(url)
        }
    }

    fun clearAll() {
        viewModelScope.launch {
            repository.deleteAll()
        }
    }
}