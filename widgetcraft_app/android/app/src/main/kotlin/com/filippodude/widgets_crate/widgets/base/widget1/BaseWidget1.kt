package com.filippodude.widgets_crate.widgets.base.widget1

import com.filippodude.widgets_crate.widgets.BaseWidgetState
import android.content.Context
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.dataStoreFile
import androidx.glance.state.GlanceStateDefinition
import com.filippodude.widgets_crate.widgets.base.StateSerializer
import java.io.File

object BaseWidget1 {
    fun getGlanceStateDefinition(defaultState: BaseWidgetState, datastoreFileIdentifier: String): GlanceStateDefinition<BaseWidgetState>{
        return object : GlanceStateDefinition<BaseWidgetState> {
            override suspend fun getDataStore(context: Context, fileKey: String) = DataStoreFactory.create(
                serializer = StateSerializer(_defaultValue = defaultState, serializer = BaseWidgetState.serializer()),
                produceFile = {getLocation(context, fileKey)}
            )
            override fun getLocation(context: Context, fileKey: String): File {
                return context.dataStoreFile("$datastoreFileIdentifier$fileKey")
            }
        }
    }
}