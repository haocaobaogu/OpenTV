package com.opentv.app.ui.input

import android.app.UiModeManager
import android.content.Context
import android.content.pm.PackageManager
import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.input.InputMode
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInputModeManager
import com.opentv.app.model.InteractionModePreference

@Immutable
data class InteractionModeState(
    val isTouchMode: Boolean,
    val isTvDevice: Boolean,
    val hasTouchscreen: Boolean,
    val preference: InteractionModePreference
) {
    /** True when TV-specific DPAD prompts and aggressive auto-focus should be active. */
    val isTvRemoteUi: Boolean get() = !isTouchMode
}

val LocalInteractionMode = compositionLocalOf {
    InteractionModeState(
        isTouchMode = false,
        isTvDevice = true,
        hasTouchscreen = false,
        preference = InteractionModePreference.AUTO
    )
}

fun isTelevisionDevice(context: Context): Boolean {
    val uiModeManager = context.getSystemService(Context.UI_MODE_SERVICE) as? UiModeManager
    if (uiModeManager?.currentModeType == Configuration.UI_MODE_TYPE_TELEVISION) {
        return true
    }
    val pm = context.packageManager
    val isLeanback = pm.hasSystemFeature(PackageManager.FEATURE_LEANBACK)
    val hasTouch = pm.hasSystemFeature(PackageManager.FEATURE_TOUCHSCREEN)
    return isLeanback && !hasTouch
}

@Composable
fun rememberInteractionModeState(
    preference: InteractionModePreference
): InteractionModeState {
    val context = LocalContext.current
    val inputModeManager = LocalInputModeManager.current
    val isTv = remember(context) { isTelevisionDevice(context) }
    val hasTouch = remember(context) {
        context.packageManager.hasSystemFeature(PackageManager.FEATURE_TOUCHSCREEN)
    }
    val systemInTouch = inputModeManager.inputMode == InputMode.Touch

    val resolvedTouch = when (preference) {
        InteractionModePreference.TOUCH_TABLET -> true
        InteractionModePreference.TV_REMOTE -> false
        InteractionModePreference.AUTO -> {
            if (isTv) {
                hasTouch && systemInTouch
            } else {
                hasTouch || systemInTouch
            }
        }
    }

    return remember(resolvedTouch, isTv, hasTouch, preference) {
        InteractionModeState(
            isTouchMode = resolvedTouch,
            isTvDevice = isTv,
            hasTouchscreen = hasTouch,
            preference = preference
        )
    }
}
