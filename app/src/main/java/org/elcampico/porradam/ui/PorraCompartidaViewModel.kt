package org.elcampico.porradam.ui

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
import org.elcampico.porradam.ui.clasificacion.FiltroClasificacion
import org.elcampico.porradam.ui.clasificacion.Participante

data class FilaResultadoPartido(
    val partido: Partido,
    val oficial: Marcador,
    val porra: Marcador?,
    val puntos: Int
)

class PorraCompartidaViewModel(application: Application) : AndroidViewModel(application) {

    val partidos = mutableStateListOf<Partido>().apply {
        addAll(JornadaJsonLoader.cargarPartidos(application))
    }

    // Pronósticos reales introducidos o editados por el usuario en Jornada
    val pronosticos = mutableStateMapOf<String, Marcador>()

    var avisoJornada by mutableStateOf<String?>(null)
        private set

    var filtroClasificacion by mutableStateOf(FiltroClasificacion.TODOS)
        private set

    var busquedaClasificacion by mutableStateOf("")
        private set

    private val puntosBaseParticipantes = listOf(
        Pair(1, Pair("Nicolas", 8)),
        Pair(2, Pair("Pablo", 6)),
        Pair(3, Pair("Joaquín", 0)),
        Pair(4, Pair("Javier", 4)),
        Pair(5, Pair("Hilario", 5)),
        Pair(6, Pair("Cristian", 9)),
        Pair(7, Pair("Gonzalo", 2)),
        Pair(8, Pair("Alejandro", 1))
    )

    // Calcula los puntos de un partido:
    // - +3 pts si clava el resultado exacto del partido
    // - +1 pt si acierta el ganador (1 o 2) sin que el partido termine en empate
    // - 0 pts si falla o si el partido queda empatado
    fun calcularPuntosPartido(oficial: Marcador, porra: Marcador?): Int {
        if (porra == null) return 0

        val esEmpateOficial = oficial.local == oficial.visitante

        return when {
            porra.local == oficial.local && porra.visitante == oficial.visitante -> 3
            !esEmpateOficial && porra.signo() == oficial.signo() -> 1
            else -> 0
        }
    }

    val resultadosJornada: List<FilaResultadoPartido>
        get() = partidos.map { partido ->
            val oficial = partido.resultado ?: Marcador(0, 0)
            val porra = pronosticos[partido.id]
            FilaResultadoPartido(
                partido = partido,
                oficial = oficial,
                porra = porra,
                puntos = calcularPuntosPartido(oficial = oficial, porra = porra)
            )
        }

    val puntosObtenidosJornada: Int
        get() = resultadosJornada.sumOf { it.puntos }

    fun cambiarPronostico(partidoId: String, nuevoMarcador: Marcador) {
        pronosticos[partidoId] = nuevoMarcador
        avisoJornada = null
    }

    fun borrarPronostico(partidoId: String) {
        pronosticos.remove(partidoId)
        avisoJornada = "Pronóstico borrado"
    }

    fun borrarTodosLosPronosticos() {
        pronosticos.clear()
        avisoJornada = "Todos los pronósticos borrados"
    }

    fun guardarPronosticos() {
        avisoJornada = "Pronósticos actualizados (${pronosticos.size} partidos)"
    }

    fun cambiarFiltroClasificacion(nuevoFiltro: FiltroClasificacion) {
        filtroClasificacion = nuevoFiltro
    }

    fun cambiarBusquedaClasificacion(texto: String) {
        busquedaClasificacion = texto
    }

    fun obtenerClasificacion(aliasUsuario: String): List<Participante> {
        val nombreActual = aliasUsuario.trim().ifEmpty { "Jugador" }

        val rankingActualizado = puntosBaseParticipantes.map { (puestoBase, datos) ->
            val (nombreBase, puntosJornadaParticipante) = datos
            val esUsuario = puestoBase == 3
            Participante(
                puesto = puestoBase,
                nombre = if (esUsuario) nombreActual else nombreBase,
                puntos = if (esUsuario) puntosObtenidosJornada else puntosJornadaParticipante,
                esUsuarioActual = esUsuario
            )
        }.sortedByDescending { it.puntos }
            .mapIndexed { indice, participante ->
                participante.copy(puesto = indice + 1)
            }

        val consulta = busquedaClasificacion.trim().lowercase()

        return rankingActualizado.filter { participante ->
            val cumpleFiltro = when (filtroClasificacion) {
                FiltroClasificacion.TODOS -> true
                FiltroClasificacion.PODIO -> participante.puesto <= 3
                FiltroClasificacion.MI_USUARIO -> participante.esUsuarioActual
            }
            val cumpleTexto = consulta.isEmpty() ||
                    participante.nombre.lowercase().contains(consulta)

            cumpleFiltro && cumpleTexto
        }
    }
}

