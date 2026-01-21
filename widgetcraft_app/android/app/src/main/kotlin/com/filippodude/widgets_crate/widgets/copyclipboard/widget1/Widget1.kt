package com.filippodude.widgets_crate.widgets.copyclipboard.widget1

import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.R
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.glance.Button
import androidx.glance.ButtonDefaults
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.state.GlanceStateDefinition
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.ImageProvider
import androidx.glance.LocalSize
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.color.ColorProvider
import androidx.glance.currentState
import androidx.glance.layout.ContentScale
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.text.Text
import com.filippodude.widgets_crate.widgets.base.widget1.BaseWidget1
import com.filippodude.widgets_crate.widgets.copyclipboard.WidgetData
import com.filippodude.widgets_crate.widgets.copyclipboard.WidgetInnerState

class Widget1 : GlanceAppWidget() {
  @Composable
  private fun GlanceContent(state: BaseWidgetState, context: Context) {

    val size = LocalSize.current
    val innerState = state.innerState as WidgetInnerState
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
              ImageProvider(R.drawable.widgets_minecraft_sign_background_0),
              ContentScale.FillBounds
            )
        ) {
            Text("I Receive")
            Button(
                text = "SEND CLIPBOARD",
                onClick = actionRunCallback<UpdateCallback>(),
                modifier = GlanceModifier.fillMaxWidth().fillMaxHeight()
                    .background(Color.Transparent),
                colors = ButtonDefaults.buttonColors(backgroundColor = ColorProvider(day = Color(0x00000000), night = Color(0x00000000)
                ))
            )
        }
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
