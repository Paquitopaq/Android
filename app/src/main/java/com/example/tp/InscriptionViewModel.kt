package com.example.tp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class InscriptionViewModel : ViewModel() {
    var pseudo by mutableStateOf("")
    var email by mutableStateOf("")
    var motDePasse by mutableStateOf("")
    var confirmation by mutableStateOf("")
    var codePostal by mutableStateOf("")
    var ville by mutableStateOf("")
    var telephone by mutableStateOf("")
}