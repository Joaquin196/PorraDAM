package org.elcampico.porradam.ui.navegacion
sealed interface Destino {
    data object Bienvenida : Destino
    data object Jornada : Destino
    data object Resultados : Destino
    data object Clasificacion : Destino
    data object Perfil : Destino
}

