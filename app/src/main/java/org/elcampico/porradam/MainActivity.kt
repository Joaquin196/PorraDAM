package org.elcampico.porradam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.elcampico.porradam.ui.navegacion.PorraApp
import org.elcampico.porradam.ui.theme.PorraDAMTheme

/**
 * Actividad principal de la aplicación. Configura el modo Edge-to-Edge
 * y establece la interfaz de usuario raíz utilizando Jetpack Compose.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PorraDAMTheme {
                // Cargamos la aplicación con la navegación por pestañas unificada
                PorraApp()
            }
        }
    }
}