package org.elcampico.porradam.ui.navegacion

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.elcampico.porradam.ui.clasificacion.PantallaClasificacion
import org.elcampico.porradam.ui.jornada.PantallaJornada
import org.elcampico.porradam.ui.resultados.PantallaResultados

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PorraApp() {
    // Estado para recordar qué pestaña está activa actualmente (empezamos en Jornada o Clasificación)
    var destinoActual by remember { mutableStateOf<Destino>(Destino.Jornada) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                shadowElevation = 8.dp
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Botón Jornada
                        BotonPestana(
                            titulo = "Jornada",
                            icono = Icons.Default.CalendarToday,
                            seleccionado = destinoActual is Destino.Jornada,
                            onClick = { destinoActual = Destino.Jornada }
                        )
                        // Botón Resultados
                        BotonPestana(
                            titulo = "Resultados",
                            icono = Icons.Default.SportsSoccer,
                            seleccionado = destinoActual is Destino.Resultados,
                            onClick = { destinoActual = Destino.Resultados }
                        )
                        // Botón Clasificación
                        BotonPestana(
                            titulo = "Clasificación",
                            icono = Icons.Default.EmojiEvents,
                            seleccionado = destinoActual is Destino.Clasificacion,
                            onClick = { destinoActual = Destino.Clasificacion }
                        )
                        // Botón Perfil
                        BotonPestana(
                            titulo = "Perfil",
                            icono = Icons.Default.Person,
                            seleccionado = destinoActual is Destino.Perfil,
                            onClick = { destinoActual = Destino.Perfil }
                        )
                    }
                    // Barra inferior decorativa del sistema
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .width(108.dp)
                                .height(4.dp)
                                .background(Color.DarkGray, shape = RoundedCornerShape(2.dp))
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        // Contenedor central que cambia de pantalla dinámicamente según el destino seleccionado
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (destinoActual) {
                is Destino.Jornada -> PantallaJornada()
                is Destino.Resultados -> PantallaResultados()
                is Destino.Clasificacion -> PantallaClasificacion()
                is Destino.Perfil -> {
                    // Pantalla temporal de Perfil mientras la creas del todo
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Pantalla de Perfil / Ajustes", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                }
            }
        }
    }
}

@Composable
private fun BotonPestana(
    titulo: String,
    icono: androidx.compose.ui.graphics.vector.ImageVector,
    seleccionado: Boolean,
    onClick: () -> Unit
) {
    val colorTint = if (seleccionado) Color(0xFF0F5132) else Color.Gray
    val pesoTexto = if (seleccionado) FontWeight.Bold else FontWeight.Normal

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        IconButton(onClick = onClick) {
            Icon(icono, contentDescription = titulo, tint = colorTint)
        }
        Text(titulo, fontSize = 11.sp, color = colorTint, fontWeight = pesoTexto)
    }
}

