/*
 * Copyright (c) 2026 TurkMesh Contributors (GPL-3.0)
 */
package org.meshtastic.feature.settings.component

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.meshtastic.feature.settings.navigation.ModuleRoute

/**
 * Controls TurkMesh "Sade Mod" (default) vs "Uzman Modu" (expert settings).
 * When false, overly technical modules and developer/risky tools stay hidden.
 */
object TurkMeshModeState {
    private val _expertMode = MutableStateFlow(false)
    val expertMode: StateFlow<Boolean> = _expertMode

    fun setExpertMode(enabled: Boolean) {
        _expertMode.value = enabled
    }

    val basicModules: Set<ModuleRoute> =
        setOf(
            ModuleRoute.MQTT,
            ModuleRoute.TELEMETRY,
            ModuleRoute.EXT_NOTIFICATION,
            ModuleRoute.RANGE_TEST,
        )
}
