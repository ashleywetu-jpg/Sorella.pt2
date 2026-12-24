package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.ui.SorellaApp
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.SorellaKenyaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SorellaKenyaTheme {
                SorellaApp()
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
fun SorellaHomePreview() {
    SorellaKenyaTheme {
        HomeScreen(
            wishlistIds = setOf("sun_06"),
            subscribedEmail = "",
            onExploreCollection = { _, _ -> },
            onNavigate = {},
            onProductClick = {},
            onWishlistClick = {},
            onSubscribeNewsletter = {}
        )
    }
}
