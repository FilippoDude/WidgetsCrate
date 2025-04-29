package com.filippodude.widgets_crate.widgets.base

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.dataStoreFile
import kotlinx.serialization.KSerializer

class BaseDefaultDatastoreRepository<T : Any> private constructor(
    appContext: Context,
    private val fileIdentifier: String,
    private val defaultState: T,
    private val serializer: KSerializer<T>
) {
    val dataStore: DataStore<T> by lazy {
        DataStoreFactory.create(
            serializer = StateSerializer(
                _defaultValue = defaultState,
                serializer = serializer
            ),
            produceFile = { appContext.dataStoreFile(fileIdentifier) }
        )
    }

    companion object {
        private val instances = mutableMapOf<String, BaseDefaultDatastoreRepository<*>>()

        @Suppress("UNCHECKED_CAST")
        fun <T : Any> getInstance(
            context: Context,
            fileIdentifier: String,
            defaultState: T,
            serializer: KSerializer<T>
        ): BaseDefaultDatastoreRepository<T> {
            val key = fileIdentifier
            return synchronized(this) {
                val existing = instances[key] as? BaseDefaultDatastoreRepository<T>
                if (existing != null) return existing

                val newRepo = BaseDefaultDatastoreRepository(
                    appContext = context.applicationContext,
                    fileIdentifier = fileIdentifier,
                    defaultState = defaultState,
                    serializer = serializer
                )
                instances[key] = newRepo
                newRepo
            }
        }
    }
}
