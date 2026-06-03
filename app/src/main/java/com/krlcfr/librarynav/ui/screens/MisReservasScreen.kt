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
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.krlcfr.librarynav.R
import com.krlcfr.librarynav.ui.data.bookCatalog
import com.krlcfr.librarynav.ui.data.reservas

@Composable
fun MisReservasScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(R.drawable.etiqueta),
                contentDescription = null,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Mis Reservas", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = "Tus reservas activas", fontSize = 16.sp)
        Spacer(modifier = Modifier.height(16.dp))

        reservas.forEach { reserva ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val coverRes = bookCatalog.find { it.title == reserva.nombreLibro }?.coverRes ?: R.drawable.libro
                    Image(
                        painter = painterResource(id = coverRes),
                        contentDescription = null,
                        modifier = Modifier.size(80.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = reserva.nombreLibro,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                        Text(
                            text = "Fecha: ${reserva.fechaReserva}",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                        Text(
                            text = reserva.estado,
                            fontSize = 14.sp,
                            color = Color(0xFF4CAF50),
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Button(
                        onClick = {
                            navController.navigate(
                                "detalle_reserva/${reserva.nombreLibro}/${reserva.fechaReserva.replace("/", "-")}/${reserva.codigoReserva}"
                            )
                        }
                    ) {
                        Text(text = "Ver Reserva")
                    }
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
