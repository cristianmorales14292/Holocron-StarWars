package com.example.holocron.ui.components

import java.io.IOException
import retrofit2.HttpException
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

fun Throwable.aMensajeUsuario(): String = when (this) {
    is IOException -> "Sin conexión. Revisa tu internet e inténtalo de nuevo."
    is HttpException -> if (code() == 404) "No encontramos ese registro en el Holocrón."
        else "El servidor tuvo un problema (${code()})."
    else -> "Ocurrió un error inesperado."
}

@Composable
fun LoadingView() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.tertiary)
    }
}

@Composable
fun ErrorView(mensaje: String, onReintentar: () -> Unit) {
    Column(
        Modifier.fillMaxWidth().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(mensaje, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(12.dp))
        Button(onClick = onReintentar) { Text("Reintentar") }
    }
}

@Composable
fun EmptyView(mensaje: String) {
    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        Text(mensaje, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview(showBackground = true)
@Composable private fun LoadingPreview() { LoadingView() }
@Preview(showBackground = true)
@Composable private fun ErrorPreview() { ErrorView("No hay conexión", {}) }
@Preview(showBackground = true)
@Composable private fun EmptyPreview() { EmptyView("No se encontraron registros") }
