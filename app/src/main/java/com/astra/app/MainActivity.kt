package com.astra.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.astra.app.ui.navigation.AstraNavGraph
import com.astra.app.ui.theme.AstraTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AstraTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = AstraTheme.colors.deepSpace
                ) {
                    AstraNavGraph()
                }
            }
        }
    }
}
