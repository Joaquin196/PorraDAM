package org.elcampico.porradam.ui.clasificacion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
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
import org.elcampico.porradam.ui.PorraCompartidaViewModel

data class Participante(
    val puesto: Int,
    val nombre: String,
    val puntos: Int,
    val esUsuarioActual: Boolean = false
)

@Composable
fun PantallaClasificacion(
    aliasUsuario: String = "",
    modifier: Modifier = Modifier,
    vm: PorraCompartidaViewModel = viewModel()
) {
    val participantes = vm.obtenerClasificacion(aliasUsuario)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F8))
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Spacer(modifier = Modifier.height(6.dp))

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = "Clasificación General",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Ranking oficial · +${vm.puntosObtenidosJornada} pts en esta jornada",
                fontSize = 13.sp,
                color = Color.Gray
            )
        }

        OutlinedTextField(
            value = vm.busquedaClasificacion,
            onValueChange = { vm.cambiarBusquedaClasificacion(it) },
            placeholder = { Text("Buscar participante...", fontSize = 13.sp) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black,
                focusedContainerColor = Color(0xFFF8F9FA),
                unfocusedContainerColor = Color(0xFFF8F9FA),
                focusedBorderColor = Color.Black,
                unfocusedBorderColor = Color(0xFFADB5BD),
                focusedPlaceholderColor = Color(0xFF6C757D),
                unfocusedPlaceholderColor = Color(0xFF6C757D),
                focusedLeadingIconColor = Color.Black,
                unfocusedLeadingIconColor = Color(0xFF495057),
                cursorColor = Color.Black
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = vm.filtroClasificacion == FiltroClasificacion.TODOS,
                onClick = { vm.cambiarFiltroClasificacion(FiltroClasificacion.TODOS) },
                label = { Text("Todos", fontSize = 12.sp) }
            )
            FilterChip(
                selected = vm.filtroClasificacion == FiltroClasificacion.PODIO,
                onClick = { vm.cambiarFiltroClasificacion(FiltroClasificacion.PODIO) },
                label = { Text("Podio", fontSize = 12.sp) }
            )
            FilterChip(
                selected = vm.filtroClasificacion == FiltroClasificacion.MI_USUARIO,
                onClick = { vm.cambiarFiltroClasificacion(FiltroClasificacion.MI_USUARIO) },
                label = { Text("Mi usuario", fontSize = 12.sp) }
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            items(
                items = participantes,
                key = { participante -> participante.nombre }
            ) { participante ->
                val colorFondo = if (participante.esUsuarioActual) {
                    Color(0xFFE8F5E9)
                } else {
                    Color.White
                }

                val textoPuntos = when {
                    participante.esUsuarioActual && vm.puntosObtenidosJornada > 0 ->
                        "+${vm.puntosObtenidosJornada} pts"
                    participante.esUsuarioActual ->
                        "0 pts"
                    else ->
                        "${participante.puntos} pts"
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
                                color = when (participante.puesto) {
                                    1 -> Color(0xFFFFD700)
                                    2 -> Color(0xFFC0C0C0)
                                    3 -> Color(0xFFCD7F32)
                                    else -> Color(0xFFE9ECEF)
                                },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "${participante.puesto}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (participante.puesto <= 3) Color.White else Color.DarkGray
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
                            text = textoPuntos,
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
    PantallaClasificacion(aliasUsuario = "kino")
}

