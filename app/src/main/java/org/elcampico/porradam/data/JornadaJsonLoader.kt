package org.elcampico.porradam.data

import android.content.Context
import org.elcampico.porradam.data.model.Equipo
import org.elcampico.porradam.data.model.Marcador
import org.elcampico.porradam.data.model.Partido
import org.json.JSONArray

object JornadaJsonLoader {
    fun cargarPartidos(context: Context, assetName: String = "jornada.json"): List<Partido> {
        return try {
            val contenido = context.assets.open(assetName).bufferedReader().use { it.readText() }
            val array = JSONArray(contenido)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    val localObj = obj.getJSONObject("local")
                    val visitanteObj = obj.getJSONObject("visitante")

                    val local = Equipo(
                        nombre = localObj.getString("nombre"),
                        iniciales = localObj.getString("iniciales"),
                        color = localObj.getLong("color")
                    )
                    val visitante = Equipo(
                        nombre = visitanteObj.getString("nombre"),
                        iniciales = visitanteObj.getString("iniciales"),
                        color = visitanteObj.getLong("color")
                    )
                    val resultado = if (obj.has("resultadoLocal") && !obj.isNull("resultadoLocal")) {
                        Marcador(
                            local = obj.getInt("resultadoLocal"),
                            visitante = obj.getInt("resultadoVisitante")
                        )
                    } else {
                        null
                    }

                    add(
                        Partido(
                            id = obj.getString("id"),
                            local = local,
                            visitante = visitante,
                            resultado = resultado
                        )
                    )
                }
            }
        } catch (_: Exception) {
            JornadaDePrueba.partidos
        }
    }
}
