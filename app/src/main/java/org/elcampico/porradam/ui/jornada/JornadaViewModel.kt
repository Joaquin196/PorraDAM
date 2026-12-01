package org.elcampico.porradam.ui.jornada

import androidx.compose.runtime.mutableStateMapOf
import androidx.lifecycle.ViewModel
import org.elcampico.porradam.data.JornadaDePrueba
import org.elcampico.porradam.data.model.Marcador
import org.elcampico.porradam.data.model.Partido

class JornadaViewModel : ViewModel() {

    // Lista de partidos de la jornada
    val partidos: List<Partido> = JornadaDePrueba.partidos

    // Pronósticos introducidos por el usuario, indexados por el ID del partido
    val pronosticos = mutableStateMapOf<String, Marcador>()

    /**
     * Actualiza el pronóstico de un partido específico.
     */
    fun cambiarPronostico(partidoId: String, nuevoMarcador: Marcador) {
        pronosticos[partidoId] = nuevoMarcador
    }

    /**
     * Guarda o envía los pronósticos de la jornada.
     */
    fun guardarPronosticos() {
        // Lógica de guardado que posteriormente conectaremos con Room / DataStore
    }
}