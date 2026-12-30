package com.ascolith.textseek.domain.model

/** A target width and height, in landscape sensor orientation, for camera image analysis. */
data class AnalysisResolution(
    val width: Int,
    val height: Int,
)

/**
 * The ordered analysis resolution choices, lowest to highest. Change the values or count here;
 * the Settings slider and camera resolution selector both derive from [options].
 */
object AnalysisResolutionPresets {

    val options: List<AnalysisResolution> = listOf(
        AnalysisResolution(width = 640, height = 480),
        AnalysisResolution(width = 800, height = 600),
        AnalysisResolution(width = 1024, height = 768),
        AnalysisResolution(width = 1280, height = 960),
        AnalysisResolution(width = 1920, height = 1440),
        AnalysisResolution(width = 2304, height = 1728),
        AnalysisResolution(width = 2560, height = 1920),
        AnalysisResolution(width = 3072, height = 2304),
        AnalysisResolution(width = 3456, height = 2592),
        AnalysisResolution(width = 4032, height = 3024),
    )

    /** The current fixed analysis resolution, kept as the fifth preset. */
    val default: AnalysisResolution = options[4]
}
