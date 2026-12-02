package com.base50.admintaxi

import com.base50.admintaxi.platform.AndroidContextHolder
import com.base50.admintaxi.platform.PlatformServices
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class Base50FirebaseService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        AndroidContextHolder.appContext = applicationContext
        val titulo = message.notification?.title ?: message.data["titulo"] ?: "Radio Taxi Base 50"
        val cuerpo = message.notification?.body ?: message.data["mensaje"] ?: "Actualización de servicio"
        val tipo = message.data["tipo"] ?: "asignado"

        PlatformServices().mostrarNotificacionLocal(titulo, cuerpo, tipo)
    }
}