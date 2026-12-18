package com.android.example.myapplication

import com.google.firebase.firestore.FirebaseFirestore

private fun erabiltzaileak() =
    FirebaseFirestore.getInstance().collection("Erabiltzaileak")

fun comprobarLogin(
    usuario: String,
    pasahitza: String,
    onResultado: (Boolean) -> Unit,
    onError: (Exception) -> Unit
) {
    erabiltzaileak()
        .whereEqualTo("usuario", usuario)
        .get()
        .addOnSuccessListener { resultado ->
            onResultado(resultado.documents.any { it.getString("pasahitza") == pasahitza })
        }
        .addOnFailureListener { onError(it) }
}

fun erregistratu(
    usuario: String,
    pasahitza: String,
    onMensaje: (String) -> Unit
) {
    erabiltzaileak()
        .whereEqualTo("usuario", usuario)
        .get()
        .addOnSuccessListener { resultado ->
            if (!resultado.isEmpty) {
                onMensaje("Erabiltzaile hori badago")
            } else {
                erabiltzaileak()
                    .add(mapOf("usuario" to usuario, "pasahitza" to pasahitza))
                    .addOnSuccessListener { onMensaje("Erregistratuta") }
                    .addOnFailureListener { onMensaje("Errorea: ${it.message}") }
            }
        }
        .addOnFailureListener { onMensaje("Errorea: ${it.message}") }
}