/*
 * Copyright (c) 2026 TurkMesh Contributors (Based on Meshtastic-Android, GPL-3.0)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package org.meshtastic.feature.settings.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.meshtastic.feature.settings.radio.RadioConfigState
import org.meshtastic.proto.Config

@Suppress("LongMethod")
@Composable
fun TurkMeshQuickSetupCard(
    state: RadioConfigState,
    enabled: Boolean,
    onApplyPreset: (includeMqttGateway: Boolean) -> Unit,
    onSendSos: (customNote: String) -> Unit = {},
    onOpenOfflineGuide: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    var pendingGatewayMode by remember { mutableStateOf<Boolean?>(null) }
    var showSosDialog by remember { mutableStateOf(false) }
    var sosNote by remember { mutableStateOf("") }
    val expertMode by TurkMeshModeState.expertMode.collectAsState()

    val lora = state.radioConfig.lora
    val primaryChannel = state.channelList.firstOrNull()
    val isTaMeshReady =
        lora?.region == Config.LoRaConfig.RegionCode.EU_868 &&
            lora.modem_preset == Config.LoRaConfig.ModemPreset.MEDIUM_FAST &&
            primaryChannel?.name == "TA_Mesh"

    pendingGatewayMode?.let { isGateway ->
        val modeLabel = if (isGateway) "TA_Mesh Gateway (MQTT Açık)" else "TA_Mesh Saf RF (Önerilen)"
        AlertDialog(
            onDismissRequest = { pendingGatewayMode = null },
            title = { Text("Türkiye Hızlı Kurulumu") },
            text = {
                Text(
                    "Bağlı cihaza $modeLabel ayarları uygulanacak:\n\n" +
                        "• Bölge: EU_868\n" +
                        "• Modem: MEDIUM_FAST (Hop: 3)\n" +
                        "• Kanal 0: TA_Mesh (Açık Topluluk Kanalı)\n" +
                        "• MQTT Uyumluluk: Ignore MQTT Kapalı, OK to MQTT Açık\n" +
                        "• Kanal 0 Uplink/Downlink: " + (if (isGateway) "Açık" else "Kapalı"),
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        pendingGatewayMode = null
                        onApplyPreset(isGateway)
                    },
                ) {
                    Text("Uygula")
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingGatewayMode = null }) {
                    Text("Vazgeç")
                }
            },
        )
    }

    if (showSosDialog) {
        AlertDialog(
            onDismissRequest = { showSosDialog = false },
            title = { Text("ACİL SOS Yayını Onayı") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        "Kanal 0 (TA_Mesh) üzerinden tüm yakındaki düğümlere GPS konumunuz ve pil yüzdenizle " +
                            "ACİL SOS çağrısı yayınlanacak. Emin misiniz?",
                    )
                    OutlinedTextField(
                        value = sosNote,
                        onValueChange = { sosNote = it.take(60) },
                        label = { Text("Kısa Not (İsteğe Bağlı)") },
                        placeholder = { Text("Örn: 2 kişi, su lazım / enkaza yakın") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            },
            confirmButton = {
                Button(
                    colors =
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError,
                    ),
                    onClick = {
                        val note = sosNote
                        showSosDialog = false
                        sosNote = ""
                        onSendSos(note)
                    },
                ) {
                    Text("ACİL SOS GÖNDER")
                }
            },
            dismissButton = {
                TextButton(onClick = { showSosDialog = false }) {
                    Text("İptal")
                }
            },
        )
    }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors =
        CardDefaults.cardColors(
            containerColor =
            if (isTaMeshReady) {
                MaterialTheme.colorScheme.secondaryContainer
            } else {
                MaterialTheme.colorScheme.primaryContainer
            },
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text =
                if (isTaMeshReady) {
                    "TurkMesh • TA_Mesh Hazır (EU_868 / MEDIUM_FAST)"
                } else {
                    "TurkMesh • Tek Tık Türkiye (TA_Mesh) Kurulumu"
                },
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color =
                if (isTaMeshReady) {
                    MaterialTheme.colorScheme.onSecondaryContainer
                } else {
                    MaterialTheme.colorScheme.onPrimaryContainer
                },
            )
            Text(
                text =
                if (!state.connected) {
                    "Tek tıkla EU_868, MEDIUM_FAST ve TA_Mesh kanalını kurmak için önce radyoyu bağlayın."
                } else {
                    "EU_868 • MEDIUM_FAST • Kanal 0: TA_Mesh • Hop: 3 ayarlarını cihaza otomatik uygular."
                },
                style = MaterialTheme.typography.bodySmall,
                color =
                if (isTaMeshReady) {
                    MaterialTheme.colorScheme.onSecondaryContainer
                } else {
                    MaterialTheme.colorScheme.onPrimaryContainer
                },
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = { pendingGatewayMode = false },
                    enabled = enabled,
                    modifier = Modifier.weight(1f),
                ) {
                    Text("TA_Mesh Saf RF")
                }
                OutlinedButton(
                    onClick = { pendingGatewayMode = true },
                    enabled = enabled,
                    modifier = Modifier.weight(1f),
                ) {
                    Text("Gateway (MQTT)")
                }
            }

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Button(
                    onClick = { showSosDialog = true },
                    enabled = state.connected,
                    colors =
                    ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error,
                        contentColor = MaterialTheme.colorScheme.onError,
                    ),
                    modifier = Modifier.weight(1f),
                ) {
                    Text("ACİL SOS")
                }
                if (onOpenOfflineGuide != null) {
                    OutlinedButton(
                        onClick = onOpenOfflineGuide,
                        modifier = Modifier.weight(1f),
                    ) {
                        Text("Kurulum Rehberi")
                    }
                }
            }

            HorizontalDivider()

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
                    Text(
                        text = "Uzman Modu",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text =
                        if (expertMode) {
                            "Tüm gelişmiş modüller, Debug, TAK ve yedekleme açık."
                        } else {
                            "Sade mod aktif — aşırı teknik ayarlar gizli."
                        },
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                Switch(
                    checked = expertMode,
                    onCheckedChange = { TurkMeshModeState.setExpertMode(it) },
                )
            }
        }
    }
}
