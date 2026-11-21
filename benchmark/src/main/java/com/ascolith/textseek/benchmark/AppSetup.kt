package com.ascolith.textseek.benchmark

import android.Manifest
import android.os.SystemClock
import androidx.test.uiautomator.By
import androidx.test.uiautomator.Direction
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.Until

/** Application ID of the app's benchmark build type, which has no suffix. */
internal const val TARGET_PACKAGE = "com.ascolith.textseek"

private const val MAIN_ACTIVITY = "$TARGET_PACKAGE.ui.MainActivity"

// The app ships English strings only, so matching on text is stable
private val VIEWFINDER = By.desc("Zoom")
private val NEXT = By.text("Next")
private val FINISH = By.text("Finish")
private val PRIVACY_AGREE = By.text("I read the license terms and agree to the Privacy Policy")

private const val VIEWFINDER_TIMEOUT_MS = 10_000L
private const val ONBOARDING_TIMEOUT_MS = 30_000L
private const val STEP_TIMEOUT_MS = 2_000L

/**
 * Leaves the app ready to start straight into the camera screen: camera permission granted and
 * onboarding completed. Both persist across iterations, so the measured launches skip them.
 */
internal fun UiDevice.prepareForStartup() {
    executeShellCommand("pm grant $TARGET_PACKAGE ${Manifest.permission.CAMERA}")
    executeShellCommand("am start -W -n $TARGET_PACKAGE/$MAIN_ACTIVITY")
    completeOnboardingIfShown()
    executeShellCommand("am force-stop $TARGET_PACKAGE")
}

internal fun UiDevice.waitForViewfinder() {
    check(wait(Until.hasObject(VIEWFINDER), VIEWFINDER_TIMEOUT_MS)) {
        "The viewfinder did not appear within $VIEWFINDER_TIMEOUT_MS ms"
    }
}

private fun UiDevice.completeOnboardingIfShown() {
    val deadline = SystemClock.uptimeMillis() + ONBOARDING_TIMEOUT_MS
    while (!hasObject(VIEWFINDER)) {
        check(SystemClock.uptimeMillis() < deadline) {
            "Neither onboarding nor the viewfinder finished within $ONBOARDING_TIMEOUT_MS ms"
        }
        val forward = findObject(NEXT) ?: findObject(FINISH)
        when {
            forward == null -> wait(Until.hasObject(VIEWFINDER), STEP_TIMEOUT_MS)
            // Only the privacy page disables the forward button, until the terms are agreed to
            !forward.isEnabled -> agreeToPrivacyPolicy()
            else -> forward.click()
        }
        waitForIdle()
    }
}

// The checkbox sits below the policy text, so it can start off screen
private fun UiDevice.agreeToPrivacyPolicy() {
    val agree = findObject(PRIVACY_AGREE)
        ?: findObjects(By.scrollable(true)).firstNotNullOfOrNull {
            it.scrollUntil(Direction.DOWN, Until.findObject(PRIVACY_AGREE))
        }
    checkNotNull(agree) { "Could not find the privacy policy checkbox" }.click()
}
