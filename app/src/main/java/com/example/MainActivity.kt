package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AshtangaHridayamApp
import com.example.ui.RemedyViewModel
import com.example.ui.theme.AshtangaHridayamTheme
import com.google.android.gms.ads.MobileAds
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        lifecycleScope.launch(Dispatchers.IO) {
            runCatching { MobileAds.initialize(this@MainActivity) {} }
        }

        setContent {
            AshtangaHridayamTheme {
                val remedyViewModel: RemedyViewModel = viewModel(
                    factory = RemedyViewModel.factory(application)
                )
                AshtangaHridayamApp(viewModel = remedyViewModel)
            }
        }
    }
}
