
package com.example.shopmate.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun ShopMateTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = lightColorScheme(),
        typography = Typography(),
        content = content
    )
}
