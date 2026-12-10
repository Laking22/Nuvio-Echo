package com.nuvio.tv.ui.newlook

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection

/**
 * The new look's own D-pad handlers think in start/end (previous card, the sidebar at the start edge), while the
 * remote sends physical Left/Right. In a right-to-left language the layout is mirrored, so Left and Right swap.
 */
internal fun Key.forLayout(rtl: Boolean): Key = if (!rtl) this else when (this) {
    Key.DirectionLeft -> Key.DirectionRight
    Key.DirectionRight -> Key.DirectionLeft
    else -> this
}

@Composable
@ReadOnlyComposable
internal fun isRtlLayout(): Boolean = LocalLayoutDirection.current == LayoutDirection.Rtl
