package dev.redmcid.liquidglass

import org.junit.Assert.assertEquals
import org.junit.Test

class LiquidGlassConfigTest {
    @Test
    fun autoSelectsLiteBeforeAndroid12AndBasicStartingAtAndroid12() {
        assertEquals(GlassTier.LITE, resolveGlassTier(GlassTier.AUTO, 26))
        assertEquals(GlassTier.LITE, resolveGlassTier(GlassTier.AUTO, 30))
        assertEquals(GlassTier.BASIC, resolveGlassTier(GlassTier.AUTO, 31))
    }

    @Test
    fun basicFallsBackToLiteOnUnsupportedAndroidVersions() {
        assertEquals(GlassTier.LITE, resolveGlassTier(GlassTier.BASIC, 26))
        assertEquals(GlassTier.LITE, resolveGlassTier(GlassTier.BASIC, 30))
        assertEquals(GlassTier.BASIC, resolveGlassTier(GlassTier.BASIC, 31))
    }

    @Test
    fun innerRimInsetStaysWithinSmallCanvasBounds() {
        assertEquals(1.5f, safeInnerRimInset(100f, 20f, 1.5f), 0f)
        assertEquals(0.25f, safeInnerRimInset(10f, 1f, 1.5f), 0f)
        assertEquals(0f, safeInnerRimInset(0f, 10f, 1.5f), 0f)
    }
}
