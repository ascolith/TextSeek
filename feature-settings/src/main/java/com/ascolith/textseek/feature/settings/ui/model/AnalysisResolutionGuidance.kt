package com.ascolith.textseek.feature.settings.ui.model

/** The trade-off message shown for the slider's current position. */
enum class AnalysisResolutionGuidance {
    FASTER_LESS_ACCURATE,
    BALANCED,
    SLOWER_MORE_ACCURATE,
}

/**
 * Maps the selected option to a trade-off band relative to the configured option count, so the
 * guidance still works when the preset list changes size.
 */
fun analysisResolutionGuidance(
    selectedIndex: Int,
    optionCount: Int,
): AnalysisResolutionGuidance {
    if (optionCount <= 1) return AnalysisResolutionGuidance.BALANCED
    val clampedIndex = selectedIndex.coerceIn(0, optionCount - 1)
    val fraction = clampedIndex.toDouble() / (optionCount - 1)
    return when {
        fraction < 1.0 / 3.0 -> AnalysisResolutionGuidance.FASTER_LESS_ACCURATE
        fraction > 2.0 / 3.0 -> AnalysisResolutionGuidance.SLOWER_MORE_ACCURATE
        else -> AnalysisResolutionGuidance.BALANCED
    }
}
