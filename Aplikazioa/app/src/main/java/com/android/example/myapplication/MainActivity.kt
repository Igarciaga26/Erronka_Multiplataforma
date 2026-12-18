package com.android.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.example.myapplication.ui.theme.MyApplicationTheme
import com.google.firebase.firestore.FirebaseFirestore
import android.app.Activity
import android.content.Intent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}





@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var erabiltzailea by remember { mutableStateOf("") }
    var pasahitza by remember { mutableStateOf("") }

    val context = LocalContext.current

    fun mensaje(texto: String) {
        Toast.makeText(context, texto, Toast.LENGTH_SHORT).show()
    }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.kripta_logo_nombre),
            contentDescription = "Kripta",
            modifier = Modifier
                .width(300.dp)
                .offset(y = (-30).dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Erabiltzailea",
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .padding(bottom = 4.dp)
        )
        OutlinedTextField(
            value = erabiltzailea,
            onValueChange = { erabiltzailea = it },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(0.7f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Pasahitza",
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .padding(bottom = 4.dp)
        )
        OutlinedTextField(
            value = pasahitza,
            onValueChange = { pasahitza = it },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(0.7f)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (erabiltzailea.isBlank() || pasahitza.isBlank()) {
                    mensaje("Bete eremu guztiak")
                } else {
                    comprobarLogin(
                        usuario = erabiltzailea.trim(),
                        pasahitza = pasahitza,
                        onResultado = { correcto ->
                            if (correcto) {
                                mensaje("Saioa hasita")
                                context.startActivity(
                                    Intent(context, Profila::class.java)
                                        .putExtra("erabiltzailea", erabiltzailea.trim())
                                )
                                (context as? Activity)?.finish()
                            } else {
                                mensaje("Erabiltzaile edo pasahitz okerra")
                            }
                        },
                        onError = { mensaje("Errorea: ${it.message}") }
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .fillMaxHeight(0.13f)
        ) {
            Text(text = "Saioa Hasi", fontSize = 17.sp)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = { /* Pendiente: registro */ },
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .fillMaxHeight(0.15f)
        ) {
            Text(text = "Erregistratu", fontSize = 17.sp)
        }


        Spacer(modifier = Modifier.weight(1f))
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}