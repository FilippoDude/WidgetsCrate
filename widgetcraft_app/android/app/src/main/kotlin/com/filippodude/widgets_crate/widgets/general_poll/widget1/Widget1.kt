package com.filippodude.widgets_crate.widgets.general_poll.widget1

import com.filippodude.widgets_crate.widgets.BaseWidgetState
import com.filippodude.widgets_crate.R
import android.content.Context
import android.util.Log
import android.widget.RemoteViews
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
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
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.background
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.ContentScale
import androidx.glance.Button
import androidx.glance.ButtonDefaults
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionParametersOf
import androidx.glance.appwidget.AndroidRemoteViews
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.color.ColorProvider
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.text.Text
import com.filippodude.widgets_crate.utils.GradientBitmapImage
import com.filippodude.widgets_crate.utils.RoundedGradientImage
import com.filippodude.widgets_crate.utils.TextToBitmapProvider
import com.filippodude.widgets_crate.utils.TextToFitBitmapProvider
import com.filippodude.widgets_crate.widgets.base.widget1.BaseWidget1
import com.filippodude.widgets_crate.widgets.general_poll.WidgetData
import com.filippodude.widgets_crate.widgets.general_poll.WidgetInnerState

class Widget1 : GlanceAppWidget() {
  @Composable
  private fun GlanceContent(state: BaseWidgetState, context: Context) {

    val size = LocalSize.current
    Log.d("TEST", size.height.toString())
    val innerState = state.innerState as WidgetInnerState
    // In logs
    // width _
    // _ height
    if (!state.deactivated) {
      Box(
        modifier = GlanceModifier
          .fillMaxSize().background(RoundedGradientImage.createRoundedGradientImage(context, size.width.value, 100.dp.value, 0xFF9B59FF.toInt(), 0xFFE256E1.toInt(), 0f))
      ) {
            Column(
              modifier = GlanceModifier
                .fillMaxSize()
                .background(Color.Transparent)

            ) {
              Row (
                modifier = if(size.height < 190.dp) (if(!innerState.votingPage) GlanceModifier.fillMaxHeight().fillMaxWidth() else GlanceModifier.height(0.dp).width(0.dp)) else GlanceModifier.height(140.dp).fillMaxWidth(),
                  //.background(RoundedGradientImage.createRoundedGradientImage(context, size.width.value, 100.dp.value, 0xFF9B59FF.toInt(), 0xFFE256E1.toInt(), 0f)),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalAlignment = Alignment.CenterVertically,

                ) {
                  Image(
                    modifier = GlanceModifier,
                    provider = TextToFitBitmapProvider.fromText(
                      context = LocalContext.current,
                      text = innerState.question,
                      fontResId = R.font.poppins_bold,
                      textColor = android.graphics.Color.rgb(255, 255, 255),
                      targetHeightDp = 46f,
                      targetWidthDp = size.width.value * 11/12,
                      shadowColor = android.graphics.Color.TRANSPARENT,
                      shadowRadius = 0f,
                      shadowDx = 0f,
                      shadowDy = 0f

                    ),
                    contentDescription = "Question"
                  )
                }
              Box (
                modifier = if (size.height < 190.dp) (if (innerState.votingPage) GlanceModifier.fillMaxSize() else GlanceModifier.height(0.dp)) else GlanceModifier.fillMaxSize()
              ){
                if(size.height < 190.dp && innerState.votingPage){
                  Button(
                    text = "",
                    onClick = actionRunCallback<UpdateCallback>( parameters = actionParametersOf(ActionParameters.Key<Boolean>("switchPage") to true)),
                    modifier = GlanceModifier.fillMaxWidth().fillMaxHeight()
                      .background(Color.Transparent),
                    colors = ButtonDefaults.buttonColors(backgroundColor = ColorProvider(day = Color(0x00000000), night = Color(0x00000000)
                    ))
                  )
                }
                Column(
                  modifier = GlanceModifier.fillMaxSize(),
                  horizontalAlignment = Alignment.CenterHorizontally,
                  verticalAlignment = Alignment.CenterVertically
                ) {

                  // FIRST BUTTON
                  Box(modifier = GlanceModifier.padding(bottom = 6.dp)) {
                    Box(
                      modifier = GlanceModifier.width(size.width * 11 / 12)
                        .height(40.dp)
                        .background(
                          RoundedGradientImage.createRoundedGradientImage(
                            context,
                            (size.width * 11 / 12).value,
                            40.dp.value,
                            if (innerState.votedOptionOnCurrent == 0) 0xFF90EE90.toInt() else 0xFFFF474C.toInt(), //0xFFAFC0C7.toInt(),
                            if (innerState.votedOptionOnCurrent == 0) 0xFF90EE90.toInt() else 0xFFFF474C.toInt(),//0xFFD0E1E5.toInt(),
                            120f,
                            borderWidth = 2f,
                            borderColor = if (innerState.votedOptionOnCurrent == 0) 0xFF90EE90.toInt() else (if (innerState.votedOptionOnCurrent != -1) 0xFFFF474C.toInt() else 0xFFFFFFFF.toInt()),
                            percentage = if (innerState.votedOptionOnCurrent != -1) (innerState.firstAnswerPercentage.toFloat() / 100) else 0f
                          )
                        )
                    ) {
                      Row(
                        modifier = GlanceModifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically
                      ) {
                        Image(
                          modifier = GlanceModifier.padding(start = 12.dp),
                          provider = TextToFitBitmapProvider.fromText(
                            context = context,
                            text = "YES",
                            fontResId = R.font.poppins_regular,
                            textColor = android.graphics.Color.rgb(255, 255, 255),
                            targetHeightDp = 30f,
                            targetWidthDp = size.width.value,
                            shadowColor = android.graphics.Color.TRANSPARENT,
                            shadowRadius = 0f,
                            shadowDx = 0f,
                            shadowDy = 0f
                          ),
                          contentDescription = "YES"
                        )
                      }
                      if (innerState.votedOptionOnCurrent != -1) {
                        Row(
                          modifier = GlanceModifier.fillMaxSize(),
                          verticalAlignment = Alignment.CenterVertically,
                          horizontalAlignment = Alignment.End
                        ) {
                          Image(
                            modifier = GlanceModifier.padding(end = 12.dp),
                            provider = TextToFitBitmapProvider.fromText(
                            context = context,
                            text = innerState.firstAnswerPercentage.toString() + "%",
                            fontResId = R.font.poppins_regular,
                            textColor = android.graphics.Color.rgb(255, 255, 255),
                            targetHeightDp = 30f,
                            targetWidthDp = size.width.value,
                            shadowColor = android.graphics.Color.TRANSPARENT,
                            shadowRadius = 0f,
                            shadowDx = 0f,
                            shadowDy = 0f
                          ),
                          contentDescription = "YES"
                          )
                        }
                      }

                      Button(
                        text = "",
                        onClick = actionRunCallback<UpdateCallback>(
                          parameters = actionParametersOf(
                            ActionParameters.Key<Int>("vote") to 0
                          )
                        ),
                        modifier = GlanceModifier.fillMaxSize()
                          .background(Color.Transparent),
                        colors = ButtonDefaults.buttonColors(
                          backgroundColor = ColorProvider(
                            day = Color(0x00000000), night = Color(0x00000000)
                          )
                        )
                      )
                    }
                  }


                  // SECOND BUTTON
                  Box(
                    modifier = GlanceModifier.width(size.width * 11 / 12)
                      .height(40.dp)
                      .background(
                        RoundedGradientImage.createRoundedGradientImage(
                          context,
                          (size.width * 11 / 12).value,
                          40.dp.value,
                          if (innerState.votedOptionOnCurrent == 1) 0xFF90EE90.toInt() else 0xFFFF474C.toInt(), //0xFFAFC0C7.toInt(),
                          if (innerState.votedOptionOnCurrent == 1) 0xFF90EE90.toInt() else 0xFFFF474C.toInt(),//0xFFD0E1E5.toInt(),
                          120f,
                          borderWidth = 2f,
                          borderColor = if (innerState.votedOptionOnCurrent == 1) 0xFF90EE90.toInt() else (if (innerState.votedOptionOnCurrent != -1) 0xFFFF474C.toInt() else 0xFFFFFFFF.toInt()),
                          percentage = if (innerState.votedOptionOnCurrent != -1) (innerState.secondAnswerPercentage.toFloat() / 100) else 0f

                        )
                      )
                  ) {
                    Row(
                      modifier = GlanceModifier.fillMaxSize(),
                      verticalAlignment = Alignment.CenterVertically
                    ) {
                      Image(
                        modifier = GlanceModifier.padding(start = 12.dp),
                        provider = TextToFitBitmapProvider.fromText(
                          context = context,
                          text = "NO",
                          fontResId = R.font.poppins_regular,
                          textColor = android.graphics.Color.rgb(255, 255, 255),
                          targetHeightDp = 30f,
                          targetWidthDp = size.width.value,
                          shadowColor = android.graphics.Color.TRANSPARENT,
                          shadowRadius = 0f,
                          shadowDx = 0f,
                          shadowDy = 0f
                        ),
                        contentDescription = "NO"
                      )
                    }
                    if (innerState.votedOptionOnCurrent != -1) {
                      Row(
                        modifier = GlanceModifier.fillMaxSize(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalAlignment = Alignment.End
                      ) {
                        Image(
                          modifier = GlanceModifier.padding(end = 12.dp),
                          provider = TextToFitBitmapProvider.fromText(
                            context = context,
                            text = innerState.secondAnswerPercentage.toString() + "%",
                            fontResId = R.font.poppins_regular,
                            textColor = android.graphics.Color.rgb(255, 255, 255),
                            targetHeightDp = 30f,
                            targetWidthDp = size.width.value,
                            shadowColor = android.graphics.Color.TRANSPARENT,
                            shadowRadius = 0f,
                            shadowDx = 0f,
                            shadowDy = 0f
                          ),
                          contentDescription = "YES"
                        )
                      }
                    }
                    Button(
                      text = "",
                      onClick = actionRunCallback<UpdateCallback>(
                        parameters = actionParametersOf(
                          ActionParameters.Key<Int>("vote") to 1
                        )
                      ),
                      modifier = GlanceModifier.fillMaxSize()
                        .background(Color.Transparent),
                      colors = ButtonDefaults.buttonColors(
                        backgroundColor = ColorProvider(
                          day = Color(0x00000000), night = Color(0x00000000)
                        )
                      )
                    )
                  }
                }
              }
          }
      }


      // Top reload
      Row(modifier = GlanceModifier.fillMaxWidth(), horizontalAlignment = Alignment.End, verticalAlignment = Alignment.Vertical.CenterVertically) {
        if (state.loading) {
          AndroidRemoteViews(
            RemoteViews(context.packageName, R.layout.progressbar_loading),
            modifier = GlanceModifier.height(25.dp).width(25.dp).padding(top = 10.dp, end = 10.dp)
          )
        } else {

          Box(
            modifier = GlanceModifier.height(25.dp).width(25.dp).padding(top = 10.dp, end = 10.dp)
          ) {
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

      }

      if(size.height < 190.dp && !innerState.votingPage){
        Button(
          text = "",
          onClick = actionRunCallback<UpdateCallback>( parameters = actionParametersOf(ActionParameters.Key<Boolean>("switchPage") to true)),
          modifier = GlanceModifier.fillMaxWidth().fillMaxHeight()
            .background(Color.Transparent),
          colors = ButtonDefaults.buttonColors(backgroundColor = ColorProvider(day = Color(0x00000000), night = Color(0x00000000)
          ))
        )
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
