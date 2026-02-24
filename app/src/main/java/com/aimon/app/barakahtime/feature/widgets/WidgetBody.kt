import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.ActionParameters
import androidx.glance.action.clickable
import androidx.glance.appwidget.CheckBox
import androidx.glance.appwidget.CircularProgressIndicator
import androidx.glance.appwidget.ProgressIndicatorDefaults
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.cornerRadius
import androidx.glance.background
import androidx.glance.color.ColorProvider
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.material3.ColorProviders
import androidx.glance.preview.ExperimentalGlancePreviewApi
import androidx.glance.preview.Preview
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import com.aimon.app.barakahtime.feature.home.presentation.HomeScreenState
import com.aimon.app.barakahtime.ui.theme.BarakahTimeTheme
import com.aimon.app.barakahtime.ui.theme.darkScheme
import com.aimon.app.barakahtime.ui.theme.lightScheme

class PrayerCompletedAction : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {

    }
}


@Composable
fun WidgetBody(state: HomeScreenState) {
    val backgroundColor = ColorProvider(day = Color(0xFF1A472A), night = Color(0xFF1A472A))
    val secondaryBackground = ColorProvider(day = Color(0xFF0D3318), night = Color(0xFF0D3318))
    val accentColor = GlanceTheme.colors.primary

    val textPrimary = ColorProvider(day = Color.White, night = Color.White)
    val textSecondary = ColorProvider(day = Color(0xFFB8E6C9), night = Color(0xFFB8E6C9))

    Box(
        modifier = GlanceModifier
            .background(accentColor)
            .padding(8.dp),
        contentAlignment = Alignment.Center,
        content = {
            Column(
                modifier = GlanceModifier,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = GlanceModifier.size(60.dp),
                        content = {
                            CircularProgressIndicator(
                                modifier = GlanceModifier.size(60.dp),
                                color = GlanceTheme.colors.inversePrimary
                            )

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = state.timeRemaining,
                                    style = TextStyle(
                                        fontSize = 8.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = textPrimary
                                    )
                                )
                                Text(
                                    text = "remaining",
                                    style = TextStyle(
                                        fontSize = 7.sp,
                                        fontWeight = FontWeight.Normal,
                                        color = textSecondary
                                    )
                                )
                            }
                        }
                    )
                    Column(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Current Prayer",
                            style = TextStyle(
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Normal,
                                color = textSecondary
                            )
                        )

                        Text(
                            text = state.currentPrayer.name,
                            style = TextStyle(
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = textPrimary
                            )
                        )
                    }

                }


                Row(
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .background(secondaryBackground)
                        .cornerRadius(8.dp)
                        .padding(2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Start",
                            style = TextStyle(
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Normal,
                                color = textSecondary
                            )
                        )
                        Text(
                            text = state.currentPrayer.startTime,
                            style = TextStyle(
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = textPrimary
                            )
                        )
                    }

                    Spacer(modifier = GlanceModifier.width(6.dp))

                    Box(
                        modifier = GlanceModifier
                            .width(2.dp)
                            .height(30.dp)
                            .background(accentColor),
                        content = {}
                    )

                    Spacer(modifier = GlanceModifier.width(6.dp))

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "End",
                            style = TextStyle(
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Normal,
                                color = textSecondary
                            )
                        )
                        Text(
                            text = state.currentPrayer.endTime,
                            style = TextStyle(
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = textPrimary
                            )
                        )
                    }
                }

                Spacer(modifier = GlanceModifier.height(4.dp))

                Row(
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .background(ColorProvider(day = Color(0x33FFFFFF), night = Color(0x33FFFFFF)))
                        .padding(horizontal = 7.dp, vertical = 5.dp)
                        .cornerRadius(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Completed ${state.currentPrayer.name} ?",
                        style = TextStyle(
                            fontSize = 6.sp,
                            fontWeight = FontWeight.Normal,
                            color = textSecondary
                        )
                    )

                    Spacer(modifier = GlanceModifier.width(8.dp))

                    Box(
                        modifier = GlanceModifier
                            .background(
                                if (state.currentPrayer.isCompleted) accentColor else secondaryBackground
                            )
                            .cornerRadius(4.dp)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                            .clickable(
                                actionRunCallback<PrayerCompletedAction>()
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Yes",
                            style = TextStyle(
                                fontSize = 6.sp,
                                fontWeight = FontWeight.Medium,
                                color = textPrimary
                            )
                        )
                    }


                }

                Spacer(modifier = GlanceModifier.height(4.dp))

                Row(
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .background(ColorProvider(day = Color(0x33FFFFFF), night = Color(0x33FFFFFF)))
                        .cornerRadius(6.dp)
                        .padding(horizontal = 7.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Next Prayer : ",
                        style = TextStyle(
                            fontSize = 6.sp,
                            fontWeight = FontWeight.Normal,
                            color = textSecondary
                        )
                    )
                    Text(
                        text = "${state.nextPrayer.name} at ${state.nextPrayer.startTime}",
                        style = TextStyle(
                            fontSize = 7.sp,
                            fontWeight = FontWeight.Bold,
                            color = textPrimary
                        )
                    )
                }
                Spacer(modifier = GlanceModifier.height(4.dp))
                Row(
                    modifier = GlanceModifier
                        .fillMaxWidth()
                        .background(secondaryBackground)
                        .cornerRadius(8.dp)
                        .padding(2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Iftar",
                            style = TextStyle(
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Normal,
                                color = textSecondary
                            )
                        )
                        Text(
                            text = state.iftarTime,
                            style = TextStyle(
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = textPrimary
                            )
                        )
                    }

                    Spacer(modifier = GlanceModifier.width(6.dp))

                    Box(
                        modifier = GlanceModifier
                            .width(2.dp)
                            .height(30.dp)
                            .background(accentColor),
                        content = {}
                    )

                    Spacer(modifier = GlanceModifier.width(6.dp))

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "Sehri",
                            style = TextStyle(
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Normal,
                                color = textSecondary
                            )
                        )
                        Text(
                            text = state.sehriTime,
                            style = TextStyle(
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = textPrimary
                            )
                        )
                    }
                }
            }
        }
    )
}

@OptIn(ExperimentalGlancePreviewApi::class)
@Preview
@Composable
fun Preview() {
    GlanceTheme(colors = MyAppWidgetGlanceColorScheme.colors) {
        WidgetBody(
            state = HomeScreenState()
        )
    }

}

object MyAppWidgetGlanceColorScheme {
    val colors = ColorProviders(
        light = lightScheme,
        dark = darkScheme
    )
}