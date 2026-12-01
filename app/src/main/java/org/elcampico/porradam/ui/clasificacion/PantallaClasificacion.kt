package org.elcampico.porradam.ui.clasificacion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Participante(
    val puesto: Int,
    val nombre: String,
    val puntos: Int,
    val esUsuarioActual: Boolean = false
)

@Composable
fun PantallaClasificacion(
    modifier: Modifier = Modifier
) {
    val listaParticipantes = listOf(
        Participante(1, "Nicolas", 142),
        Participante(2, "Pablo", 135),
        Participante(3, "Joaquín", 128, esUsuarioActual = true),
        Participante(4, "Javier", 115),
        Participante(5, "Hilario", 110),
        Participante(6, "Cristian", 98),
        Participante(7, "Gonzalo", 95),
        Participante(8, "Alejandro", 88)
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F8))
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = "Clasificación General",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Ranking oficial de la temporada",
                fontSize = 13.sp,
                color = Color.Gray
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            itemsIndexed(listaParticipantes) { index, participante ->
                val puestoReal = index + 1
                val colorFondo = if (participante.esUsuarioActual) {
                    Color(0xFFE8F5E9)
                } else {
                    Color.White
                }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = colorFondo),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = when (puestoReal) {
                                    1 -> Color(0xFFFFD700)
                                    2 -> Color(0xFFC0C0C0)
                                    3 -> Color(0xFFCD7F32)
                                    else -> Color(0xFFE9ECEF)
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "$puestoReal",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (puestoReal <= 3) Color.White else Color.DarkGray
                                    )
                                }
                            }

                            Text(
                                text = participante.nombre,
                                fontSize = 16.sp,
                                fontWeight = if (participante.esUsuarioActual) FontWeight.Bold else FontWeight.Medium,
                                color = Color.Black
                            )
                        }

                        Text(
                            text = "${participante.puntos} pts",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F5132)
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaClasificacionPreview() {
    PantallaClasificacion()
}

