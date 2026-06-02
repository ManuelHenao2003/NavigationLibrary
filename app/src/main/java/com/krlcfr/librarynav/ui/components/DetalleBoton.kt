package com.krlcfr.librarynav.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.krlcfr.librarynav.ui.data.BookItem

@Composable
fun DetailButton(book: BookItem, navController: NavController) {
    Button(onClick = {
        navController.navigate("detail/${book.title}")
    }) {
        Text(text = "Ver Detalle")
    }
}