package com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.widget1

import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.R
import android.content.Context
import android.widget.RemoteViews
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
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
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.LocalContext
import androidx.glance.LocalSize
import androidx.glance.appwidget.AndroidRemoteViews
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.color.ColorProvider
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.ContentScale
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.text.Text
import com.filippodude.widgets_crate.utils.BitmapUtilities
import com.filippodude.widgets_crate.utils.TextToBitmapProvider
import com.filippodude.widgets_crate.utils.TextToFitBitmapProvider
import com.filippodude.widgets_crate.widgets.base.widget1.BaseWidget1
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.WidgetData
import com.filippodude.widgets_crate.widgets.minecraft_server_fetcher.WidgetInnerState
import java.util.Calendar

class Widget1 : GlanceAppWidget() {
  @Composable
  private fun GlanceContent(state: BaseWidgetState, context: Context) {

    val size = LocalSize.current

    val innerState = state.innerState as WidgetInnerState

    // In logs
    // width _
    // _ height

    val backgroundGlanceModifier = if (innerState.backgroundId == 0) GlanceModifier.fillMaxSize().background(
      ImageProvider(R.drawable.widgets_minecraft_background_0),
      ContentScale.Crop
    ) else GlanceModifier.fillMaxSize().background(Color.Transparent)

    // In logs
    // width _
    // _ height
    if (!state.deactivated) {
      Box {
        Column(
          modifier = backgroundGlanceModifier
        ) {

          Box(
            modifier = GlanceModifier.padding(8.dp).defaultWeight()
          ) {
            Column( // General Column
              modifier = GlanceModifier.fillMaxSize()
            ) {
              Row( // Top Row
                modifier = GlanceModifier.fillMaxWidth().padding(top = 28.dp)
              ) {
                Image(
                  provider = ImageProvider(
                    BitmapUtilities.base64ToBitmap(
                      context,
                      innerState.serverIcon
                    )
                  ),
                  contentDescription = "Server icon",
                  modifier = GlanceModifier.width(60.dp).height(60.dp)
                )

                Column(
                  modifier = GlanceModifier.padding(start = 10.dp),
                  verticalAlignment = Alignment.Vertical.CenterVertically
                ) {
                  Image(
                    modifier = GlanceModifier,
                    provider = TextToBitmapProvider.fromText(
                      context = LocalContext.current,
                      text = innerState.serverIp,
                      fontResId = R.font.minecraft_regular,
                      textSize = 68f,
                      textColor = android.graphics.Color.rgb(245, 233, 175),
                      bgColor = android.graphics.Color.TRANSPARENT
                    ),
                    contentDescription = "Ip"
                  )
                  Image(
                    modifier = GlanceModifier,
                    provider = TextToBitmapProvider.fromText(
                      context = LocalContext.current,
                      text = innerState.serverVersion,
                      fontResId = R.font.minecraft_regular,
                      textSize = 60f,
                      textColor = android.graphics.Color.rgb(125, 235, 93),
                      bgColor = android.graphics.Color.TRANSPARENT
                    ),
                    contentDescription = "Ip"
                  )
                }
              }
              Row(
                modifier = GlanceModifier.fillMaxWidth().padding(top = 4.dp)
              ) {
                Column {

                  Image(
                    modifier = GlanceModifier,
                    provider = TextToBitmapProvider.fromText(
                      context = LocalContext.current,
                      text = "Players: " + innerState.playersNumber.toString() + "/" + innerState.playerMaxNumber.toString(),
                      fontResId = R.font.minecraft_regular,
                      textSize = 72f,
                      textColor = android.graphics.Color.rgb(245, 233, 175),
                      bgColor = android.graphics.Color.TRANSPARENT
                    ),
                    contentDescription = "Ip"
                  )

                }
              }
            }
          }
          if (size.height > 200.dp) {
            Box(
              modifier = GlanceModifier.fillMaxWidth()
                .background(
                  if (innerState.backgroundId == 0)
                    Color(0xBF000000)
                  else
                    Color(0x00000000)
                ).height(80.dp),
              contentAlignment = Alignment.Center
            ) {
              Image(
                modifier = GlanceModifier,
                provider = TextToFitBitmapProvider.fromText(
                  context = LocalContext.current,
                  text = innerState.serverDescription,
                  fontResId = R.font.minecraft_regular,
                  textColor = android.graphics.Color.rgb(245, 233, 175),
                  targetHeightDp = 80f,
                  targetWidthDp = size.width.value

                ),
                contentDescription = "Ip"
              )

            }
          }
        }
        Row(modifier = GlanceModifier.fillMaxWidth(), horizontalAlignment = Alignment.End, verticalAlignment = Alignment.Vertical.CenterVertically) {
          if (state.loading) {
            AndroidRemoteViews(
              RemoteViews(context.packageName, R.layout.progressbar_loading),
              modifier = GlanceModifier.height(25.dp).width(25.dp).padding(top = 10.dp, end = 10.dp)
            )
          } else {

            if(innerState.old){
              Image(
                modifier = GlanceModifier.padding(top = 10.dp),
                provider = TextToBitmapProvider.fromText(
                  context = LocalContext.current,
                  text = innerState.lastUpdateTime,
                  fontResId = R.font.minecraft_regular,
                  textSize = 40f,
                  textColor = android.graphics.Color.argb(128, 245, 233, 175),
                  bgColor = android.graphics.Color.TRANSPARENT
                ),
                contentDescription = "Time old"
              )
            } else {
              Image(
                modifier = GlanceModifier.padding(top = 10.dp),
                provider = TextToBitmapProvider.fromText(
                  context = LocalContext.current,
                  text = innerState.lastUpdateTime,
                  fontResId = R.font.minecraft_regular,
                  textSize = 40f,
                  textColor = android.graphics.Color.rgb(245, 233, 175),
                  bgColor = android.graphics.Color.TRANSPARENT
                ),
                contentDescription = "Time"
              )
            }
            Box(
              modifier = GlanceModifier.height(25.dp).width(25.dp).padding(top = 10.dp, end = 10.dp)
            ) {
              /*AndroidRemoteViews(
                RemoteViews(context.packageName, R.layout.progressbar_ready),
                modifier = GlanceModifier.height(25.dp).width(25.dp)
              )*/
              Image(
                provider = ImageProvider(R.drawable.spinner_icon),
                modifier = GlanceModifier.size(15.dp),
                contentDescription = "spinner",
                contentScale = ContentScale.Fit
              )
              Button(
                text = "",
                onClick = actionRunCallback<UpdateCallback>(),
                modifier = GlanceModifier.fillMaxWidth().fillMaxHeight()
                  .background(Color.Transparent),
                colors = ButtonDefaults.buttonColors(backgroundColor = ColorProvider(day = Color(0x00000000), night = Color(0x00000000)
                ))
              )
            }
          }

          /*Image(
            provider = ImageProvider(R.drawable.spinner), // Use the AVD spinner
            contentDescription = "Loading Spinner",
            modifier = GlanceModifier.height(25.dp).width(25.dp).padding(top = 10.dp, end = 10.dp)
          )*/
        }

        /*
              Button(
          text = "TEST",
          onClick = actionRunCallback<UpdateCallback>()

        )
        */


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
