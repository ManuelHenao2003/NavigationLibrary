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
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.krlcfr.librarynav.R
import com.krlcfr.librarynav.ui.components.DetailButton
import com.krlcfr.librarynav.ui.data.bookCatalog

@Composable
fun LibroScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
            ) {
            Image(painter = painterResource(R.drawable.libro),
                contentDescription = "logo",
                modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = "Mis Libros", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(16.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))

        Text(text = "Elige un libro para mas detalles", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(32.dp))


        bookCatalog.forEach { book ->
            Card(modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically) {
                Image(painter = painterResource(id = book.coverRes),contentDescription = null,
                    modifier = Modifier.size(100.dp))

                Text(text = book.title, modifier = Modifier.weight(1f))
                DetailButton(book = book, navController = navController)
            }
        }
            Spacer(modifier = Modifier.height(8.dp))
        }


        }
    }



