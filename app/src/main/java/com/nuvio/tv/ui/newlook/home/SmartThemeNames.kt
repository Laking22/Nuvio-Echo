package com.nuvio.tv.ui.newlook.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import com.nuvio.tv.R
import com.nuvio.tv.core.home.smart.TraktHighlightSource

/**
 * The Smart Highlights' own names in the app's language, by theme id: the built-in catalogue's themes and Trakt's
 * spotlight. A theme from a user's list (MDBList) isn't here and keeps the list's own name.
 */
internal val SmartThemeNameRes: Map<String, Int> = mapOf(
    "butler_did_it" to R.string.smart_theme_butler_did_it,
    "tear_jerker" to R.string.smart_theme_tear_jerker,
    "grab_the_tissues" to R.string.smart_theme_grab_the_tissues,
    "back_to_back_action" to R.string.smart_theme_back_to_back_action,
    "short_watches" to R.string.smart_theme_short_watches,
    "back_in_blood" to R.string.smart_theme_back_in_blood,
    "zero_to_hero" to R.string.smart_theme_zero_to_hero,
    "hero_to_zero" to R.string.smart_theme_hero_to_zero,
    "enemies_to_lovers" to R.string.smart_theme_enemies_to_lovers,
    "love_triangle" to R.string.smart_theme_love_triangle,
    "heist_night" to R.string.smart_theme_heist_night,
    "didnt_see_that_coming" to R.string.smart_theme_didnt_see_that_coming,
    "feel_good" to R.string.smart_theme_feel_good,
    "mind_benders" to R.string.smart_theme_mind_benders,
    "time_loop" to R.string.smart_theme_time_loop,
    "edge_of_your_seat" to R.string.smart_theme_edge_of_your_seat,
    "laugh_out_loud" to R.string.smart_theme_laugh_out_loud,
    "true_story" to R.string.smart_theme_true_story,
    "coming_of_age" to R.string.smart_theme_coming_of_age,
    "survival_mode" to R.string.smart_theme_survival_mode,
    "lost_in_space" to R.string.smart_theme_lost_in_space,
    "road_trip" to R.string.smart_theme_road_trip,
    "bump_in_the_night" to R.string.smart_theme_bump_in_the_night,
    "grown_up_animation" to R.string.smart_theme_grown_up_animation,
    "binge_weekend" to R.string.smart_theme_binge_weekend,
    "timeless_classics" to R.string.smart_theme_timeless_classics,
    "hidden_gems" to R.string.smart_theme_hidden_gems,
    "order_in_the_court" to R.string.smart_theme_order_in_the_court,
    "spy_games" to R.string.smart_theme_spy_games,
    "found_family" to R.string.smart_theme_found_family,
    TraktHighlightSource.SPOTLIGHT_ID to R.string.home_row_trending_week
)

/** [SmartThemeNameRes] resolved for the current language; read again when the configuration changes. */
@Composable
internal fun rememberSmartThemeNames(): Map<String, String> {
    val resources = LocalContext.current.resources
    val configuration = LocalConfiguration.current
    return remember(resources, configuration) { SmartThemeNameRes.mapValues { resources.getString(it.value) } }
}
