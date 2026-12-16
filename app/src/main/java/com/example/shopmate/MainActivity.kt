
package com.example.shopmate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.shopmate.navigation.AppNavigation
import com.example.shopmate.ui.theme.ShopMateTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ShopMateTheme {
                AppNavigation()
            }
        }
    }
}
