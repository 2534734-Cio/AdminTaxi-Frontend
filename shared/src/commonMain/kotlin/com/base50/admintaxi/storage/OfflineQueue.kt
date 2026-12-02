package com.base50.admintaxi.storage

import com.base50.admintaxi.network.TaxiApiService

sealed class AccionPendiente {
    data class CambiarEstado(val servicioId: Int, val nuevoEstado: String) : AccionPendiente()
    data class ReportarIncidencia(val tipo: String, val descripcion: String) : AccionPendiente()
}

object OfflineQueue {
    private val pendientes = mutableListOf<AccionPendiente>()

    fun agregar(accion: AccionPendiente) {
        pendientes.add(accion)
    }

    fun cantidadPendientes(): Int = pendientes.size

    suspend fun sincronizar(token: String, api: TaxiApiService): Int {
        if (pendientes.isEmpty()) return 0
        val iterator = pendientes.iterator()
        var sincronizadas = 0

        while (iterator.hasNext()) {
            val accion = iterator.next()
            val resultado = when (accion) {
                is AccionPendiente.CambiarEstado ->
                    api.cambiarEstadoServicio(token, accion.servicioId, accion.nuevoEstado)
                is AccionPendiente.ReportarIncidencia ->
                    api.enviarIncidencia(token, accion.tipo, accion.descripcion)
            }
            if (resultado.isSuccess) {
                iterator.remove()
                sincronizadas++
            }
        }
        return sincronizadas
    }
}