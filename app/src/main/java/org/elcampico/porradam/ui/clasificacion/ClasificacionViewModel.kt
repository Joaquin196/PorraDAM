package org.elcampico.porradam.ui.clasificacion

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

enum class FiltroClasificacion {
    TODOS,
    PODIO,
    MI_USUARIO
}

class ClasificacionViewModel : ViewModel() {

    private val participantesBase = listOf(
        Participante(1, "Nicolas", 8),
        Participante(2, "Pablo", 6),
        Participante(3, "Joaquín", 7, esUsuarioActual = true),
        Participante(4, "Javier", 4),
        Participante(5, "Hilario", 5),
        Participante(6, "Cristian", 9),
        Participante(7, "Gonzalo", 2),
        Participante(8, "Alejandro", 1)
    )

    var filtroActual by mutableStateOf(FiltroClasificacion.TODOS)
        private set

    var busqueda by mutableStateOf("")
        private set

    val participantesFiltrados: List<Participante>
        get() = participantesBase.filter { participante ->
            val cumpleFiltro = when (filtroActual) {
                FiltroClasificacion.TODOS -> true
                FiltroClasificacion.PODIO -> participante.puesto <= 3
                FiltroClasificacion.MI_USUARIO -> participante.esUsuarioActual
            }
            val consulta = busqueda.trim().lowercase()
            val cumpleNombre = consulta.isEmpty() ||
                    participante.nombre.lowercase().contains(consulta)

            cumpleFiltro && cumpleNombre
        }

    fun cambiarFiltro(nuevoFiltro: FiltroClasificacion) {
        filtroActual = nuevoFiltro
    }

    fun cambiarBusqueda(texto: String) {
        busqueda = texto
    }
}