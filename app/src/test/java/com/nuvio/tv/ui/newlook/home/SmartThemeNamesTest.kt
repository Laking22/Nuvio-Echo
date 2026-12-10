package com.nuvio.tv.ui.newlook.home

import com.nuvio.tv.core.home.smart.SmartHighlightCatalog
import org.junit.Assert.assertTrue
import org.junit.Test

class SmartThemeNamesTest {
    @Test
    fun everyCatalogueThemeHasATranslatableName() {
        val missing = SmartHighlightCatalog.themes.map { it.id }.filterNot { it in SmartThemeNameRes }
        assertTrue("Add smart_theme_<id> strings for: $missing", missing.isEmpty())
    }
}
