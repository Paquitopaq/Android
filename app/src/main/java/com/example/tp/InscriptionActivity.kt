package com.example.tp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.example.tp.ui.theme.TPTheme

class InscriptionActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TPTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Inscription()
                    }
                }
            }
        }
    }
}

@Composable
fun Inscription() {
    var pseudo by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var codePostal by remember { mutableStateOf("") }
    var ville by remember { mutableStateOf("") }
    var telephone by remember { mutableStateOf("") }

        Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
            TextField(
                value = pseudo,
                onValueChange = { pseudo = it },
                label = { Text("Pseudo") },
                placeholder = { Text("pseudo") }
            )

            TextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                placeholder = { Text("email") }
            )

            TextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Mot de passe") },
                placeholder = { Text("password") }
            )

            TextField(
                value = confirm,
                onValueChange = { confirm = it },
                label = { Text("Confirmation Mot de passe") },
                placeholder = { Text("confirm") }
            )

            TextField(
                value = codePostal,
                onValueChange = { codePostal = it },
                label = { Text("Code Postal") },
                placeholder = { Text("codePostal") }
            )

            TextField(
                value = ville,
                onValueChange = { ville = it },
                label = { Text("Ville") },
                placeholder = { Text("ville") }
            )

            TextField(
                value = telephone,
                onValueChange = { telephone = it },
                label = { Text("Téléphone") },
                placeholder = { Text("telephone") }
            )

            Button(onClick = {  }) {
                Text("S'inscrire")
            }
    }
}
