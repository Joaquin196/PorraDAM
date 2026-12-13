package org.elcampico.porradam.ui.navegacion

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import org.elcampico.porradam.ui.PorraCompartidaViewModel
import org.elcampico.porradam.ui.clasificacion.PantallaClasificacion
import org.elcampico.porradam.ui.jornada.PantallaBienvenida
import org.elcampico.porradam.ui.jornada.PantallaJornada
import org.elcampico.porradam.ui.perfil.PantallaPerfil
import org.elcampico.porradam.ui.resultados.PantallaResultados

@Composable
fun PorraApp() {
    var rutaActual by rememberSaveable { mutableStateOf("bienvenida") }
    var aliasUsuario by rememberSaveable { mutableStateOf("") }
    var codigoGrupo by rememberSaveable { mutableStateOf("") }

    val owner = checkNotNull(LocalViewModelStoreOwner.current)
    val porraVm: PorraCompartidaViewModel = viewModel(owner)

    val destino: Destino = when (rutaActual) {
        "bienvenida" -> Destino.Bienvenida
        "resultados" -> Destino.Resultados
        "clasificacion" -> Destino.Clasificacion
        "perfil" -> Destino.Perfil
        else -> Destino.Jornada
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (destino !is Destino.Bienvenida) {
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
                            BotonPestana(
                                titulo = "Jornada",
                                icono = Icons.Default.CalendarToday,
                                seleccionado = destino is Destino.Jornada,
                                onClick = { rutaActual = "jornada" }
                            )
                            BotonPestana(
                                titulo = "Resultados",
                                icono = Icons.Default.SportsSoccer,
                                seleccionado = destino is Destino.Resultados,
                                onClick = { rutaActual = "resultados" }
                            )
                            BotonPestana(
                                titulo = "Clasificación",
                                icono = Icons.Default.EmojiEvents,
                                seleccionado = destino is Destino.Clasificacion,
                                onClick = { rutaActual = "clasificacion" }
                            )
                            BotonPestana(
                                titulo = "Perfil",
                                icono = Icons.Default.Person,
                                seleccionado = destino is Destino.Perfil,
                                onClick = { rutaActual = "perfil" }
                            )
                        }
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
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (destino) {
                is Destino.Bienvenida -> PantallaBienvenida(
                    onEntrarClick = { alias, codigo ->
                        aliasUsuario = alias.trim().ifEmpty { "Jugador DAM" }
                        codigoGrupo = codigo.trim().ifEmpty { "DAM-2026" }
                        rutaActual = "jornada"
                    }
                )
                is Destino.Jornada -> PantallaJornada(
                    aliasUsuario = aliasUsuario,
                    codigoGrupo = codigoGrupo,
                    vm = porraVm
                )
                is Destino.Resultados -> PantallaResultados(
                    vm = porraVm
                )
                is Destino.Clasificacion -> PantallaClasificacion(
                    aliasUsuario = aliasUsuario,
                    vm = porraVm
                )
                is Destino.Perfil -> PantallaPerfil(
                    aliasUsuario = aliasUsuario,
                    codigoGrupo = codigoGrupo,
                    onGuardarPerfil = { nuevoAlias, nuevoCodigo ->
                        aliasUsuario = nuevoAlias
                        codigoGrupo = nuevoCodigo
                    }
                )
            }
        }
    }
}

@Composable
private fun BotonPestana(
    titulo: String,
    icono: ImageVector,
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

