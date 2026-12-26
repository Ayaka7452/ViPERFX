package com.ayaka7452.viperfx.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.ayaka7452.viperfx.data.model.DsPreset
import com.ayaka7452.viperfx.data.model.EqPreset
import com.ayaka7452.viperfx.effect.BuiltinPresets

@Composable
fun resolvePresetName(preset: EqPreset): String {
    val resId = preset.nameKey?.let { BuiltinPresets.EQ_PRESET_NAME_RES[it] }
    return if (resId != null) stringResource(resId) else preset.name
}

@Composable
fun resolvePresetName(preset: DsPreset): String {
    val resId = preset.nameKey?.let { BuiltinPresets.DS_PRESET_NAME_RES[it] }
    return if (resId != null) stringResource(resId) else preset.name
}
