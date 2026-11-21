package com.ascolith.textseek.core.data.keyvalue

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import co.touchlab.kermit.Logger
import com.ascolith.textseek.core.common.di.ApplicationScope
import java.io.IOException
import javax.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/**
 * Reads the key-value store from disk in the background as the process starts. The splash screen
 * waits on the onboarding flag, so starting the read here overlaps it with creating the activity.
 * DataStore caches what it reads, so later reads don't touch the disk again.
 */
class KeyValueStorePreloader @Inject constructor(
    private val dataStore: DataStore<Preferences>,
    @param:ApplicationScope private val applicationScope: CoroutineScope,
) {
    fun preload() {
        applicationScope.launch {
            try {
                dataStore.data.first()
            } catch (e: IOException) {
                // AndroidKeyValueStore handles the failure when the value is actually read
                Logger.w(e) { "Failed to preload the key-value store" }
            }
        }
    }
}
