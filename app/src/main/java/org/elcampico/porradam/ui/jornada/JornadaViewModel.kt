package org.elcampico.porradam.ui.jornada

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import org.elcampico.porradam.data.JornadaJsonLoader
import org.elcampico.porradam.data.model.Marcador
import org.elcampico.porradam.data.model.Partido

enum class FiltroJornada {
    TODOS,
    CON_PRONOSTICO,
    SIN_PRONOSTICO
}

class JornadaViewModel(application: Application) : AndroidViewModel(application) {

    val partidos = mutableStateListOf<Partido>().apply {
        addAll(JornadaJsonLoader.cargarPartidos(application))
    }

    val pronosticos = mutableStateMapOf<String, Marcador>()

    var filtroActual by mutableStateOf(FiltroJornada.TODOS)
        private set

    var textoBusqueda by mutableStateOf("")
        private set

    var aviso by mutableStateOf<String?>(null)
        private set

    val partidosFiltrados: List<Partido>
        get() = partidos.filter { partido ->
            val tienePronostico = pronosticos.containsKey(partido.id)
            val cumpleFiltro = when (filtroActual) {
                FiltroJornada.TODOS -> true
                FiltroJornada.CON_PRONOSTICO -> tienePronostico
                FiltroJornada.SIN_PRONOSTICO -> !tienePronostico
            }
            val consulta = textoBusqueda.trim().lowercase()
            val cumpleBusqueda = consulta.isEmpty() ||
                    partido.local.nombre.lowercase().contains(consulta) ||
                    partido.visitante.nombre.lowercase().contains(consulta)

            cumpleFiltro && cumpleBusqueda
        }

    fun cambiarFiltro(nuevoFiltro: FiltroJornada) {
        filtroActual = nuevoFiltro
    }

    fun cambiarBusqueda(nuevoTexto: String) {
        textoBusqueda = nuevoTexto
    }

    // Crear o editar pronóstico
    fun cambiarPronostico(partidoId: String, nuevoMarcador: Marcador) {
        pronosticos[partidoId] = nuevoMarcador
        aviso = null
    }

    // Borrar pronóstico de un partido
    fun borrarPronostico(partidoId: String) {
        pronosticos.remove(partidoId)
        aviso = "Pronóstico borrado"
    }

    // Borrar todos los pronósticos
    fun borrarTodos() {
        pronosticos.clear()
        aviso = "Todos los pronósticos eliminados"
    }

    fun guardarPronosticos() {
        aviso = "Guardados ${pronosticos.size} pronósticos"
    }
}