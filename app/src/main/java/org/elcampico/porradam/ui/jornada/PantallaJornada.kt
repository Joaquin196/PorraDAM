package org.elcampico.porradam.ui.jornada

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.elcampico.porradam.data.model.Marcador
import org.elcampico.porradam.ui.components.PartidoCard

@Composable
fun PantallaJornada(
    modifier: Modifier = Modifier,
    vm: JornadaViewModel = viewModel()
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F8))
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Jornada 1",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Tu porra para esta jornada",
                fontSize = 14.sp,
                color = Color.Gray
            )
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = Color(0xFFFFF3CD),
            border = BorderStroke(1.dp, Color(0xFFFFEEBA))
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.CalendarToday,
                    contentDescription = null,
                    tint = Color(0xFF856404),
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Se cierra el: Sáb 12 oct · 16:00",
                    fontSize = 13.sp,
                    color = Color(0xFF856404),
                    fontWeight = FontWeight.Medium
                )
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(
                items = vm.partidos,
                key = { partido -> partido.id }
            ) { partido ->
                val pronosticoActual = vm.pronosticos[partido.id] ?: Marcador(0, 0)

                PartidoCard(
                    partido = partido,
                    pronostico = pronosticoActual,
                    onCambioPronostico = { nuevoMarcador ->
                        vm.cambiarPronostico(partido.id, nuevoMarcador)
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaJornadaPreview() {
    PantallaJornada()
}

