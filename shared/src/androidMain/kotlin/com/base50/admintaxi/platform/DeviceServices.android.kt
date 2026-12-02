package com.base50.admintaxi.platform

import android.Manifest
import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Looper
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import com.google.android.gms.location.*
import com.google.firebase.messaging.FirebaseMessaging

object AndroidContextHolder {
    lateinit var appContext: Context
}

actual class PlatformServices {
    private val context: Context get() = AndroidContextHolder.appContext

    @SuppressLint("MissingPermission")
    actual fun iniciarRastreoGps(onUbicacionActualizada: (CoordenadasGps) -> Unit) {
        val tienePermiso = ActivityCompat.checkSelfPermission(
            context, Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

        if (!tienePermiso) return

        val fusedClient = LocationServices.getFusedLocationProviderClient(context)
        val request = LocationRequest.Builder(Priority.PRIORITY_HIGH_ACCURACY, 15_000L)
            .setMinUpdateIntervalMillis(10_000L)
            .build()

        fusedClient.requestLocationUpdates(
            request,
            object : LocationCallback() {
                override fun onLocationResult(result: LocationResult) {
                    result.lastLocation?.let { loc ->
                        onUbicacionActualizada(CoordenadasGps(loc.latitude, loc.longitude))
                    }
                }
            },
            Looper.getMainLooper()
        )
    }

    actual fun mostrarNotificacionLocal(titulo: String, mensaje: String, tipo: String) {
        val channelId = "base50_servicios_channel"
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Servicios Radio Taxi Base 50",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Alertas de servicios asignados, reasignados o cancelados"
                enableVibration(true)
            }
            manager.createNotificationChannel(channel)
        }

        val notif = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(titulo)
            .setContentText(mensaje)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        manager.notify(System.currentTimeMillis().toInt(), notif)
    }

    actual fun obtenerTokenPush(onTokenRecibido: (String) -> Unit) {
        runCatching {
            FirebaseMessaging.getInstance().token.addOnSuccessListener { token ->
                onTokenRecibido(token)
            }
        }
    }
}