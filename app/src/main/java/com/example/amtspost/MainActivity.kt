package com.example.amtspost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.amtspost.data.Repository
import com.example.amtspost.ui.App
import com.example.amtspost.ui.theme.AmtspostTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Repository.Configuration.context = this
        this.filesDir
        enableEdgeToEdge()
        setContent {
            AmtspostTheme {
                App()
            }
        }
    }
}