package com.ascolith.textseek.feature.settings

import com.ascolith.textseek.feature.settings.ui.model.AnalysisResolutionGuidance
import com.ascolith.textseek.feature.settings.ui.model.analysisResolutionGuidance
import org.junit.Assert.assertEquals
import org.junit.Test

class AnalysisResolutionGuidanceTest {

    @Test
    fun `ten options split into low, balanced, and high bands`() {
        val guidance = (0..9).map { analysisResolutionGuidance(it, optionCount = 10) }

        assertEquals(
            listOf(
                AnalysisResolutionGuidance.FASTER_LESS_ACCURATE,
                AnalysisResolutionGuidance.FASTER_LESS_ACCURATE,
                AnalysisResolutionGuidance.FASTER_LESS_ACCURATE,
                AnalysisResolutionGuidance.BALANCED,
                AnalysisResolutionGuidance.BALANCED,
                AnalysisResolutionGuidance.BALANCED,
                AnalysisResolutionGuidance.BALANCED,
                AnalysisResolutionGuidance.SLOWER_MORE_ACCURATE,
                AnalysisResolutionGuidance.SLOWER_MORE_ACCURATE,
                AnalysisResolutionGuidance.SLOWER_MORE_ACCURATE,
            ),
            guidance,
        )
    }

    @Test
    fun `guidance adapts to any option count`() {
        assertEquals(AnalysisResolutionGuidance.FASTER_LESS_ACCURATE, analysisResolutionGuidance(0, 3))
        assertEquals(AnalysisResolutionGuidance.BALANCED, analysisResolutionGuidance(1, 3))
        assertEquals(AnalysisResolutionGuidance.SLOWER_MORE_ACCURATE, analysisResolutionGuidance(2, 3))

        assertEquals(AnalysisResolutionGuidance.FASTER_LESS_ACCURATE, analysisResolutionGuidance(0, 2))
        assertEquals(AnalysisResolutionGuidance.SLOWER_MORE_ACCURATE, analysisResolutionGuidance(1, 2))
    }

    @Test
    fun `a single option is balanced and out-of-range indices are clamped`() {
        assertEquals(AnalysisResolutionGuidance.BALANCED, analysisResolutionGuidance(0, 1))
        assertEquals(AnalysisResolutionGuidance.BALANCED, analysisResolutionGuidance(0, 0))
        assertEquals(
            AnalysisResolutionGuidance.FASTER_LESS_ACCURATE,
            analysisResolutionGuidance(-5, 10),
        )
        assertEquals(
            AnalysisResolutionGuidance.SLOWER_MORE_ACCURATE,
            analysisResolutionGuidance(99, 10),
        )
    }
}
