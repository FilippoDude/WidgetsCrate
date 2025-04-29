package com.filippodude.widgets_crate.widgets.minecraft_time.widget1

import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.R
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.state.GlanceStateDefinition
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.ImageProvider
import androidx.glance.appwidget.SizeMode
import androidx.glance.currentState
import androidx.glance.layout.ContentScale
import androidx.glance.layout.fillMaxSize
import androidx.glance.text.Text
import com.filippodude.widgets_crate.widgets.base.widget1.BaseWidget1
import com.filippodude.widgets_crate.widgets.minecraft_time.WidgetData
import java.util.Calendar

class Widget1 : GlanceAppWidget() {
  @Composable
  private fun GlanceContent(state: BaseWidgetState, context: Context) {

    val calendar = Calendar.getInstance()
    val hour = calendar.get(Calendar.HOUR_OF_DAY)

    var image : ImageProvider = ImageProvider(R.drawable.widgets_minecraft_time_background_0_top);
    when (hour) {
      in 21..23, in 0..5 -> {
        image = ImageProvider(R.drawable.widgets_minecraft_time_background_0_night)
      }
      in 6..11 -> {
        image = ImageProvider(R.drawable.widgets_minecraft_time_background_0_sunrise)
      }
      in 12..17 -> {
        image = ImageProvider(R.drawable.widgets_minecraft_time_background_0_top)
      }
      in 18..20 -> {
        image = ImageProvider(R.drawable.widgets_minecraft_time_background_0_sunset)
      }
    }

    // In logs
    // width _
    // _ height
    if (!state.deactivated) {
      Box(
        modifier = GlanceModifier
          .fillMaxSize()
      ) {
        Column(
          modifier = GlanceModifier
            .fillMaxSize()
            .background(
              image,
              ContentScale.Crop
            )
        ) {}
      }
    } else {
      Box {
        Column(
          modifier = GlanceModifier
            .fillMaxSize()
        ) {
          Text("Deactivated")
        }
      }
    }
  }



  /* ---- NO TOUCHING ---- */
  override val sizeMode: SizeMode get() = SizeMode.Exact
  override val stateDefinition: GlanceStateDefinition<BaseWidgetState> get() = BaseWidget1.getGlanceStateDefinition(WidgetData.DEFAULT_STATE, WidgetData.DATASTORE_FILE_IDENTIFIER)
  override suspend fun provideGlance(context: Context, id: GlanceId) { provideContent { GlanceContent(currentState(), context) } }
  /* !---- NO TOUCHING ----! */
}
