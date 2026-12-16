
package com.example.shopmate.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ShoppingScreen() {

    val products = remember {
        mutableStateListOf(
            "Mlijeko",
            "Kruh",
            "Jaja",
            "Sir",
            "Jabuke"
        )
    }

    val checkedProducts = remember {
        mutableStateListOf<String>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Moj popis kupovine",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(products) { product ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Checkbox(
                        checked = product in checkedProducts,
                        onCheckedChange = { checked ->

                            if (checked) {
                                checkedProducts.add(product)
                            } else {
                                checkedProducts.remove(product)
                            }
                        }
                    )

                    Text(
                        text = product,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Kupljeno: ${checkedProducts.size}/${products.size}"
        )
    }
}
