package com.ascolith.textseek.core.data.keyvalue

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import java.io.IOException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class KeyValueStorePreloaderTest {

    @Test
    fun `preload reads the store`() = runTest {
        val dataStore = CountingDataStore { emptyPreferences() }

        KeyValueStorePreloader(dataStore, applicationScope = this).preload()
        advanceUntilIdle()

        assertEquals(1, dataStore.reads)
    }

    // The scope has no exception handler, so an escaped failure would crash the app at launch
    @Test
    fun `a failed read does not escape the application scope`() = runTest {
        val dataStore = CountingDataStore { throw IOException("unreadable") }

        KeyValueStorePreloader(dataStore, applicationScope = this).preload()
        advanceUntilIdle()

        assertEquals(1, dataStore.reads)
    }

    private class CountingDataStore(
        private val read: suspend () -> Preferences,
    ) : DataStore<Preferences> {
        var reads = 0

        override val data: Flow<Preferences> = flow {
            reads++
            emit(read())
        }

        override suspend fun updateData(transform: suspend (Preferences) -> Preferences): Preferences =
            error("Not used by the preloader")
    }
}
