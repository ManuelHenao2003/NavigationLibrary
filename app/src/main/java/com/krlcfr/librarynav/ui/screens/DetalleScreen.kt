package com.krlcfr.librarynav.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.krlcfr.librarynav.ui.data.bookCatalog
import com.krlcfr.librarynav.R


@Composable
fun DetalleScreen(navController: NavController, bookTitle: String?) {
    val currentBook = bookCatalog.find { it.title == bookTitle }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Image(
            painter = painterResource(id = currentBook?.coverRes ?: R.drawable.logo),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().height(250.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Row () {
            Text(text = "Nombre:", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = currentBook?.title ?: "")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row (){
            Text(text = "Autor:", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = currentBook?.author ?: "")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row (){
            Text(text = "Categoría:", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = currentBook?.category ?: "", color = Color(0xFF6650A4))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Descripción:", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = currentBook?.synopsis ?: "")
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { navController.navigate("confirmation/${currentBook?.title}") },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF9800)
            )
        ) {
            Image(
                painter = painterResource(id = R.drawable.etiqueta),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Reservar Libro")
        }
    }
}