package com.base50.admintaxi.platform

data class CoordenadasGps(
    val latitud: Double,
    val longitud: Double
) {
    fun formatear(): String = "${formatCoord(latitud)}, ${formatCoord(longitud)}"
    private fun formatCoord(v: Double): String {
        val entero = (v * 100000).toLong() / 100000.0
        return entero.toString()
    }
}

expect class PlatformServices() {
    fun iniciarRastreoGps(onUbicacionActualizada: (CoordenadasGps) -> Unit)
    fun mostrarNotificacionLocal(titulo: String, mensaje: String, tipo: String)
    fun obtenerTokenPush(onTokenRecibido: (String) -> Unit)
}