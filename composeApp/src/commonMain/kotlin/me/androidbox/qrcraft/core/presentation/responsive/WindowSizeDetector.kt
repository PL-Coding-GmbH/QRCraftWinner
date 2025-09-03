package me.androidbox.qrcraft.core.presentation.responsive

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.dp

// FEEDBACK: If you don't have many "special" rules on specific device
// configurations, window size classes are intended to be worked with directly.
// Problems of this approach:
// - Not very reliable and gives you false results (e.g. mobile landscape could be categorized
// as tablet which is incorrect)
@Composable
fun getDeviceType(): WindowSizeClass {
    val density = LocalDensity.current
    val windowInfo = LocalWindowInfo.current
    val widthPx = windowInfo.containerSize.width

    val widthDp = with(density) { widthPx.toDp() }

    return if (widthDp < 600.dp) {
        WindowSizeClass.MOBILE
    } else WindowSizeClass.TABLET
}