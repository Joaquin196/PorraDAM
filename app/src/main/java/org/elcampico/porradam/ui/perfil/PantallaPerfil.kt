package org.elcampico.porradam.ui.perfil

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaPerfil(
    aliasUsuario: String,
    codigoGrupo: String,
    onGuardarPerfil: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var aliasDraft by rememberSaveable(aliasUsuario) {
        mutableStateOf(aliasUsuario)
    }
    var codigoDraft by rememberSaveable(codigoGrupo) {
        mutableStateOf(codigoGrupo)
    }
    var mensajeConfirmacion by rememberSaveable {
        mutableStateOf<String?>(null)
    }

    val coloresCampo = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.Black,
        unfocusedTextColor = Color.Black,
        focusedContainerColor = Color(0xFFF8F9FA),
        unfocusedContainerColor = Color(0xFFF8F9FA),
        focusedBorderColor = Color.Black,
        unfocusedBorderColor = Color(0xFFADB5BD),
        focusedLabelColor = Color.Black,
        unfocusedLabelColor = Color(0xFF495057),
        focusedPlaceholderColor = Color(0xFF6C757D),
        unfocusedPlaceholderColor = Color(0xFF6C757D),
        cursorColor = Color.Black
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F8))
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = "Perfil",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Edita tu alias y código de grupo sin salir de la app",
                fontSize = 13.sp,
                color = Color.Gray
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Datos del jugador",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                OutlinedTextField(
                    value = aliasDraft,
                    onValueChange = {
                        aliasDraft = it
                        mensajeConfirmacion = null
                    },
                    label = { Text("Alias") },
                    placeholder = { Text("Ej. kino") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = coloresCampo,
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = codigoDraft,
                    onValueChange = {
                        codigoDraft = it
                        mensajeConfirmacion = null
                    },
                    label = { Text("Código de grupo") },
                    placeholder = { Text("Ej. DAM-2026") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = coloresCampo,
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {
                        val aliasLimpio = aliasDraft.trim().ifEmpty { "Jugador DAM" }
                        val codigoLimpio = codigoDraft.trim().ifEmpty { "DAM-2026" }
                        aliasDraft = aliasLimpio
                        codigoDraft = codigoLimpio
                        onGuardarPerfil(aliasLimpio, codigoLimpio)
                        mensajeConfirmacion = "Cambios guardados: $aliasLimpio · $codigoLimpio"
                    },
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(vertical = 12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black,
                        contentColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Guardar cambios",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White
                    )
                }
            }
        }

        if (mensajeConfirmacion != null) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFD1E7DD),
                border = BorderStroke(1.dp, Color(0xFFBADBCC))
            ) {
                Text(
                    text = mensajeConfirmacion ?: "",
                    modifier = Modifier.padding(12.dp),
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF0F5132)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaPerfilPreview() {
    PantallaPerfil(
        aliasUsuario = "kino",
        codigoGrupo = "DAM-2026",
        onGuardarPerfil = { _, _ -> }
    )
}

