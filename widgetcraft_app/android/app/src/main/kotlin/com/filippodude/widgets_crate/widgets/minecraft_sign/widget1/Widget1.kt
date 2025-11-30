package com.filippodude.widgets_crate.widgets.minecraft_sign.widget1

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
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalSize
import androidx.glance.appwidget.SizeMode
import androidx.glance.currentState
import androidx.glance.layout.ContentScale
import androidx.glance.layout.fillMaxSize
import androidx.glance.text.Text
import com.filippodude.widgets_crate.utils.FixedFourRowBitmapProvider
import com.filippodude.widgets_crate.widgets.base.widget1.BaseWidget1
import com.filippodude.widgets_crate.widgets.minecraft_sign.WidgetData
import com.filippodude.widgets_crate.widgets.minecraft_sign.WidgetInnerState
import com.filippodude.widgets_crate.widgets.minecraft_sign.getColorFromInnerState
import java.util.Calendar

class Widget1 : GlanceAppWidget() {
  @Composable
  private fun GlanceContent(state: BaseWidgetState, context: Context) {

    val size = LocalSize.current
    val innerState = state.innerState as WidgetInnerState
    // In logs
    // width _
    // _ height
    var image : ImageProvider = FixedFourRowBitmapProvider.fromRows(
      context = context,
      rowTexts = listOf(innerState.row1, innerState.row2, innerState.row3, innerState.row4),
      fontResId = R.font.minecraft_regular,
        textColor = getColorFromInnerState(innerState),
      widthDp = size.width.value,
      heightDp = size.height.value
    )
  when (innerState.rowsNumber) {
      2 -> {
          image = FixedFourRowBitmapProvider.fromRows(
              context = context,
              rowMode = FixedFourRowBitmapProvider.RowMode.TWO_BIG_ROWS,
              rowTexts = listOf(innerState.row1, innerState.row2),
              textColor = getColorFromInnerState(innerState),
              fontResId = R.font.minecraft_regular,
              widthDp = size.width.value,
              heightDp = size.height.value
          )
      }
      3 -> {
          image = FixedFourRowBitmapProvider.fromRows(
              context = context,
              rowMode = FixedFourRowBitmapProvider.RowMode.THREE_ROWS,
              rowTexts = listOf(innerState.row1, innerState.row2, innerState.row3),
              fontResId = R.font.minecraft_regular,
              textColor = getColorFromInnerState(innerState),
              widthDp = size.width.value,
              heightDp = size.height.value
          )
      }
      1 -> {
          image = FixedFourRowBitmapProvider.fromRows(
              context = context,
              rowMode = FixedFourRowBitmapProvider.RowMode.ONE_ROW,
              rowTexts = listOf(innerState.row1),
              textColor = getColorFromInnerState(innerState),
              fontResId = R.font.minecraft_regular,
              widthDp = size.width.value,
              heightDp = size.height.value
          )
      }
  }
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
          Image(
            modifier = GlanceModifier.fillMaxSize(),
            provider = image,
            contentDescription = "Ip"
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
