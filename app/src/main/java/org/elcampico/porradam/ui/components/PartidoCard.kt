package org.elcampico.porradam.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.elcampico.porradam.data.model.Equipo
import org.elcampico.porradam.data.model.Marcador
import org.elcampico.porradam.data.model.Partido

@Composable
fun PartidoCard(
    partido: Partido,
    pronostico: Marcador?,
    onCambioPronostico: (Marcador) -> Unit,
    onBorrarPronostico: () -> Unit,
    modifier: Modifier = Modifier
) {
    val marcadorActual = pronostico ?: Marcador(0, 0)

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (pronostico != null) "Pronóstico guardado" else "Sin pronóstico",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (pronostico != null) Color(0xFF0F5132) else Color(0xFF495057)
                )
                if (pronostico != null) {
                    TextButton(
                        onClick = onBorrarPronostico,
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 0.dp)
                    ) {
                        Text(
                            text = "Borrar",
                            fontSize = 12.sp,
                            color = Color(0xFF842029),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            FilaEdicionEquipo(
                equipo = partido.local,
                goles = marcadorActual.local,
                onGolesChange = { nuevosGoles ->
                    onCambioPronostico(marcadorActual.copy(local = maxOf(0, nuevosGoles)))
                }
            )

            FilaEdicionEquipo(
                equipo = partido.visitante,
                goles = marcadorActual.visitante,
                onGolesChange = { nuevosGoles ->
                    onCambioPronostico(marcadorActual.copy(visitante = maxOf(0, nuevosGoles)))
                }
            )
        }
    }
}

@Composable
private fun FilaEdicionEquipo(
    equipo: Equipo,
    goles: Int,
    onGolesChange: (Int) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EscudoEquipo(equipo = equipo)
            Text(
                text = equipo.nombre,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black
            )
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFF8F9FA),
                border = BorderStroke(1.dp, Color(0xFFADB5BD))
            ) {
                Text(
                    text = "$goles",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                SmallFloatingActionButton(
                    onClick = { onGolesChange(goles + 1) },
                    modifier = Modifier.size(20.dp),
                    containerColor = Color(0xFFE9ECEF),
                    contentColor = Color.Black
                ) {
                    Text(
                        text = "▲",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
                SmallFloatingActionButton(
                    onClick = { onGolesChange(goles - 1) },
                    modifier = Modifier.size(20.dp),
                    containerColor = Color(0xFFE9ECEF),
                    contentColor = Color.Black
                ) {
                    Text(
                        text = "▼",
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }
            }
        }
    }
}

