package org.elcampico.porradam.ui.resultados

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import org.elcampico.porradam.data.JornadaJsonLoader
import org.elcampico.porradam.data.model.Marcador
import org.elcampico.porradam.data.model.Partido
import org.elcampico.porradam.domain.calcularPuntos

data class DetalleResultado(
    val partido: Partido,
    val oficial: Marcador,
    val porra: Marcador,
    val puntos: Int
)

class ResultadosViewModel(application: Application) : AndroidViewModel(application) {

    private val pronosticosEjemplo = mapOf(
        "j1-p1" to Marcador(2, 1), // Pleno (8 pts)
        "j1-p2" to Marcador(2, 0), // Signo + goles visitante (4 pts)
        "j1-p3" to Marcador(1, 0), // Goles local (2 pts)
        "j1-p4" to Marcador(1, 1), // Fallo (0 pts)
        "j1-p5" to Marcador(1, 0)  // Pleno (8 pts)
    )

    val detalles: List<DetalleResultado> =
        JornadaJsonLoader.cargarPartidos(application).map { partido ->
            val oficial = partido.resultado ?: Marcador(0, 0)
            val porra = pronosticosEjemplo[partido.id] ?: Marcador(0, 0)
            DetalleResultado(
                partido = partido,
                oficial = oficial,
                porra = porra,
                puntos = calcularPuntos(real = oficial, porra = porra)
            )
        }

    val totalPuntosJornada: Int
        get() = detalles.sumOf { it.puntos }
}
