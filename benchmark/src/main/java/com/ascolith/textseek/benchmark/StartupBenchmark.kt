package com.ascolith.textseek.benchmark

import androidx.benchmark.macro.BaselineProfileMode
import androidx.benchmark.macro.CompilationMode
import androidx.benchmark.macro.StartupMode
import androidx.benchmark.macro.StartupTimingMetric
import androidx.benchmark.macro.junit4.MacrobenchmarkRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Cold start from the launcher to a live viewfinder.
 *
 * Reports timeToInitialDisplayMs (first frame) and timeToFullDisplayMs (the camera screen's
 * ReportDrawnWhen, once the viewfinder has a surface).
 */
@RunWith(AndroidJUnit4::class)
class StartupBenchmark {

    @get:Rule
    val benchmarkRule = MacrobenchmarkRule()

    @Before
    fun prepareApp() {
        UiDevice.getInstance(InstrumentationRegistry.getInstrumentation()).prepareForStartup()
    }

    /** No ahead-of-time compilation: a fresh install before any profile applies. */
    @Test
    fun coldStartupNoCompilation() = coldStartup(CompilationMode.None())

    /** Compiled with the bundled profiles, as after install from Play. Fails if none ship. */
    @Test
    fun coldStartupWithProfiles() = coldStartup(CompilationMode.Partial(BaselineProfileMode.Require))

    private fun coldStartup(compilationMode: CompilationMode) = benchmarkRule.measureRepeated(
        packageName = TARGET_PACKAGE,
        metrics = listOf(StartupTimingMetric()),
        compilationMode = compilationMode,
        startupMode = StartupMode.COLD,
        iterations = ITERATIONS,
        setupBlock = { pressHome() },
    ) {
        startActivityAndWait()
        // Keeps the trace running until the app reports fully drawn
        device.waitForViewfinder()
    }

    private companion object {
        const val ITERATIONS = 10
    }
}
