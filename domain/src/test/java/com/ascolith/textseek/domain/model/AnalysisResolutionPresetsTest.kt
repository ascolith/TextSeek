package com.ascolith.textseek.domain.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AnalysisResolutionPresetsTest {

    @Test
    fun `there are ten ordered presets from lowest to highest resolution`() {
        val options = AnalysisResolutionPresets.options

        assertEquals(10, options.size)
        assertEquals(options, options.sortedBy { it.width * it.height })
        assertEquals(options.distinct(), options)
    }

    @Test
    fun `every preset has a 4 by 3 aspect ratio`() {
        AnalysisResolutionPresets.options.forEach { resolution ->
            assertEquals(resolution.toString(), resolution.width * 3, resolution.height * 4)
        }
    }

    @Test
    fun `the default is 1920x1440 and the fifth preset`() {
        assertEquals(AnalysisResolution(1920, 1440), AnalysisResolutionPresets.default)
        assertEquals(AnalysisResolutionPresets.default, AnalysisResolutionPresets.options[4])
        assertTrue(AnalysisResolutionPresets.options.contains(AnalysisResolutionPresets.default))
    }
}
