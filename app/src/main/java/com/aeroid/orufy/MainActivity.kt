package com.aeroid.orufy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.aeroid.orufy.data.local.db.DatabaseProvider
import com.aeroid.orufy.data.repositoryImp.HistoryRepository
import com.aeroid.orufy.navigation.AppNavigation
import com.aeroid.orufy.presentation.AppViewModel
import com.aeroid.orufy.ui.theme.OrufyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val dao = DatabaseProvider
            .getDatabase(this)
            .historyDao()

        val repository = HistoryRepository(dao)

        setContent {
            val appViewModel = AppViewModel(repository)

            OrufyTheme {
                AppNavigation(appViewModel = appViewModel)
            }
        }
    }
}
