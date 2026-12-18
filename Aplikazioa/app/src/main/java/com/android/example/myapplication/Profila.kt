package com.android.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.android.example.myapplication.ui.theme.MyApplicationTheme

class Profila : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val erabiltzailea = intent.getStringExtra("erabiltzailea") ?: ""
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ProfilaPantaila(
                        erabiltzailea = erabiltzailea,
                        modifier = Modifier.padding(innerPadding),
                        onPartidaHistoria = { /* TODO */ },
                        onDatuakAldatu = { /* TODO */ },
                        onSaioaItxi = {
                            startActivity(Intent(this@Profila, MainActivity::class.java))
                            finish()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProfilaPantaila(
    erabiltzailea: String,
    modifier: Modifier = Modifier,
    onPartidaHistoria: () -> Unit = {},
    onDatuakAldatu: () -> Unit = {},
    onSaioaItxi: () -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        // Círculo de la foto de perfil
        Box(
            modifier = Modifier
                .size(120.dp)
                .border(3.dp, MaterialTheme.colorScheme.onSurface, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profil argazkia",
                modifier = Modifier.size(72.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = erabiltzailea,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.weight(1f))

        Spacer(modifier = Modifier.weight(1f))

        // Opciones a ancho completo
        HorizontalDivider(thickness = 3.dp, color = MaterialTheme.colorScheme.onSurface)
        OpzioErrenkada(
            testua = "Partida historia",
            ikonoa = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            onClick = onPartidaHistoria
        )
        HorizontalDivider(thickness = 3.dp, color = MaterialTheme.colorScheme.onSurface)
        OpzioErrenkada(
            testua = "Datuak aldatu",
            ikonoa = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            onClick = onDatuakAldatu
        )
        HorizontalDivider(thickness = 3.dp, color = MaterialTheme.colorScheme.onSurface)
        OpzioErrenkada(
            testua = "Saioa itxi",
            ikonoa = Icons.AutoMirrored.Filled.ExitToApp,
            onClick = onSaioaItxi
        )
        HorizontalDivider(thickness = 3.dp, color = MaterialTheme.colorScheme.onSurface)

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Composable
private fun OpzioErrenkada(
    testua: String,
    ikonoa: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = testua, style = MaterialTheme.typography.bodyLarge)
        Icon(imageVector = ikonoa, contentDescription = testua)
    }
}