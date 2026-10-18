package com.icescream.voltianix.data

/**
 * Configuración de la flota en un solo lugar.
 *
 * Antes el ID estaba escrito a mano en [com.icescream.voltianix.ui.screens.unit.UnitViewModel]
 * y en la pantalla del mapa. Los IDs de documento (EV-001…EV-008) los define voltianix_simulator
 * y coinciden con las etiquetas de la web.
 */
object FleetConfig {

    /**
     * Unidad que se muestra en el mapa y en la pantalla de Unidad.
     *
     * TODO: cuando exista login, este ID debe venir del usuario que inició sesión.
     */
    const val DEFAULT_VEHICLE_ID = "EV-001"

    const val VEHICLES_COLLECTION = "vehicles"

    const val ALERTS_COLLECTION = "alerts"

    /**
     * Cuántas alertas se traen del historial.
     *
     * El historial solo crece; sin tope, cada arranque descargaba la colección completa.
     */
    const val ALERTS_LIMIT = 200L
}
