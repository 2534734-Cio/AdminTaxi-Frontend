package com.base50.admintaxi

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.base50.admintaxi.models.LoginResponse
import com.base50.admintaxi.network.TaxiApiService
import com.base50.admintaxi.ui.ChoferHomeScreen
import com.base50.admintaxi.ui.ClienteHomeScreen
import com.base50.admintaxi.ui.LoginScreen
import com.base50.admintaxi.ui.theme.Base50Theme

@Composable
fun App() {
    val api = remember { TaxiApiService() }
    var sesion by remember { mutableStateOf<LoginResponse?>(null) }

    Base50Theme {
        Surface(modifier = Modifier.fillMaxSize()) {
            when (sesion?.rol) {
                "chofer" -> ChoferHomeScreen(
                    token = sesion!!.token,
                    nombreChofer = sesion!!.nombre,
                    api = api,
                    onLogout = { sesion = null }
                )
                "cliente" -> ClienteHomeScreen(
                    token = sesion!!.token,
                    nombreCliente = sesion!!.nombre,
                    api = api,
                    onLogout = { sesion = null }
                )
                else -> LoginScreen(api = api, onLoginSuccess = { sesion = it })
            }
        }
    }
}