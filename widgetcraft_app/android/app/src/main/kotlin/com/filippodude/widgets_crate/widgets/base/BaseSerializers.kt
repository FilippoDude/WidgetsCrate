package com.filippodude.widgets_crate.widgets.base

import androidx.datastore.core.Serializer
import kotlinx.serialization.KSerializer
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

class StateSerializer<T : Any>(private val _defaultValue: T, private val serializer: KSerializer<T>) : Serializer<T> {

    override val defaultValue: T
        get() = _defaultValue

    override suspend fun readFrom(input: InputStream): T {
        val string = input.bufferedReader().use { it.readText() }
        return Json.decodeFromString(serializer, string)
    }

    override suspend fun writeTo(t: T, output: OutputStream) {
        val json = Json.encodeToString(serializer, t)
        output.write(json.toByteArray())
    }
}