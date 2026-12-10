package com.nuvio.tv.ui.util

import android.content.res.Resources
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import com.nuvio.tv.R

/**
 * How a runtime is written ("1h 52m"), from the runtime_* strings in the app's language. The formatters take one so
 * they stay plain functions; [English] is the default for tests and for callers without resources.
 */
data class RuntimeUnits(
    /** `%1$dh %2$dm` */
    val hoursMinutes: String = "%1\$dh %2\$dm",
    /** `%1$dh` */
    val hours: String = "%1\$dh",
    /** `%1$dm` */
    val minutes: String = "%1\$dm"
) {
    /** [totalMinutes] as hours and minutes; null for zero or less (TMDB's "unknown"). */
    fun format(totalMinutes: Int): String? {
        if (totalMinutes <= 0) return null
        val h = totalMinutes / 60
        val m = totalMinutes % 60
        return when {
            h > 0 && m > 0 -> String.format(hoursMinutes, h, m)
            h > 0 -> String.format(hours, h)
            else -> String.format(minutes, m)
        }
    }

    companion object {
        val English = RuntimeUnits()
    }
}

fun Resources.runtimeUnits(): RuntimeUnits = RuntimeUnits(
    hoursMinutes = getString(R.string.runtime_hours_minutes),
    hours = getString(R.string.runtime_hours),
    minutes = getString(R.string.runtime_minutes_short)
)

/** [RuntimeUnits] for the current language; read again when the configuration changes. */
@Composable
fun rememberRuntimeUnits(): RuntimeUnits {
    val resources = LocalContext.current.resources
    val configuration = LocalConfiguration.current
    return remember(resources, configuration) { resources.runtimeUnits() }
}
