plugins {
    alias(libs.plugins.android.test)
}

// Macrobenchmarks of the app's benchmark build. Run on a physical device, not an emulator:
//   ./gradlew :benchmark:connectedBenchmarkAndroidTest
// Results land in benchmark/build/outputs/connected_android_test_additional_output/.
android {
    namespace = "com.ascolith.textseek.benchmark"
    compileSdk = libs.versions.androidCompileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.androidMinSdk.get().toInt()
        targetSdk = libs.versions.androidTargetSdk.get().toInt()

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        // Pairs with the app's benchmark build type. Only the test APK is debuggable, which
        // doesn't affect the app's timings.
        create("benchmark") {
            isDebuggable = true
            signingConfig = getByName("debug").signingConfig
            matchingFallbacks += listOf("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    targetProjectPath = ":app"
    experimentalProperties["android.experimental.self-instrumenting"] = true
}

dependencies {
    implementation(libs.androidx.test.ext.junit)
    implementation(libs.androidx.test.uiautomator)
    implementation(libs.androidx.benchmark.macro.junit4)
}

// Benchmarking a debug build would measure the wrong thing, so it's the only variant
androidComponents {
    beforeVariants(selector().all()) { variant ->
        variant.enable = variant.buildType == "benchmark"
    }
}
