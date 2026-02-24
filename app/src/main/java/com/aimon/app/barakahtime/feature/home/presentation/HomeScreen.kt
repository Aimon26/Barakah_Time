package com.aimon.app.barakahtime.feature.home.presentation
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.aimon.app.barakahtime.R
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

data class PrayerTime(
    val name: String,
    val startTime: String,
    val endTime:String,
    val isCompleted: Boolean = false,
    val isCurrentPrayer: Boolean = false
)

object BarakahColors {
    val DarkGreen = Color(0xFF0D3318)
    val MediumGreen = Color(0xFF1A472A)
    val LightGreen = Color(0xFF2D5A3D)
    val AccentGreen = Color(0xFF4CAF50)
    val GoldAccent = Color(0xFFFFD700)
    val SoftGold = Color(0xFFFFF4CC)
    val TextPrimary = Color(0xFFFFFFFF)
    val TextSecondary = Color(0xFFB8E6C9)
    val CardBackground = Color(0xFF1E5631)
    val SurfaceGlow = Color(0x33FFFFFF)
}

@Composable
fun HomeScreen(
    navController: NavController,
    onPrayerComplete: (String) -> Unit = {},
    onNavigateToLeaderboard: () -> Unit = {},
    viewModel: HomeViewModel= hiltViewModel()
) {
    val userName by viewModel.userName
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val infiniteTransition = rememberInfiniteTransition(label = "background")
    val glowAnimation by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.7f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow"
    )
    LaunchedEffect(Unit) {
        viewModel.getPrayerTimes(
            lat = 23.8103,  // Dhaka latitude
            lng = 90.4125,  // Dhaka longitude
            method = 1,     // Your calculation method
            school = 1     // Your school
        )
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        BarakahColors.DarkGreen,
                        BarakahColors.MediumGreen,
                        BarakahColors.DarkGreen
                    )
                )
            )
    ) {

        IslamicPatternBackground(glowAnimation)

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Spacer(modifier = Modifier.height(20.dp)) }
            item {
                WelcomeHeader(userName = userName, streak = state.streak)
            }
            item {
                CurrentPrayerCard(
                    prayer = state.currentPrayer,
                    timeRemaining = state.timeRemaining,
                    progress = state.progress,
                    onComplete = { onPrayerComplete(state.currentPrayer.name) }
                )
            }

            // Ramadan Times Row
            item {
                RamadanTimesRow(
                    iftarTime = state.iftarTime,
                    sehriTime = state.sehriTime
                )
            }
            item {
                NextPrayerCard(prayer = state.nextPrayer)
            }
            item {
                TodayProgressCard(
                    completionRate = state.todayCompletionRate,
                    prayers = state.prayers
                )
            }
            item {
                LeaderboardPreviewCard(onNavigate = onNavigateToLeaderboard)
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
fun IslamicPatternBackground(glowAlpha: Float) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val centerX = size.width / 2
        val centerY = size.height / 3
        val radius = size.width / 3

        repeat(8) { index ->
            val angle = (index * 45f) * (PI / 180f).toFloat()
            val x = centerX + radius * cos(angle)
            val y = centerY + radius * sin(angle)

            drawCircle(
                color = BarakahColors.LightGreen.copy(alpha = glowAlpha * 0.15f),
                radius = 80f,
                center = Offset(x, y)
            )
        }

        drawCircle(
            color = BarakahColors.AccentGreen.copy(alpha = glowAlpha * 0.1f),
            radius = radius,
            center = Offset(centerX, centerY)
        )
    }
}

@Composable
fun WelcomeHeader(userName: String, streak: Int) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "السلام عليكم",
            fontSize = 20.sp,
            color = BarakahColors.TextSecondary,
            fontWeight = FontWeight.Light
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = userName,
            fontSize = 32.sp,
            color = BarakahColors.TextPrimary,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier
                .background(
                    BarakahColors.GoldAccent.copy(alpha = 0.15f),
                    RoundedCornerShape(20.dp)
                )
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("🔥", fontSize = 20.sp)
            Text(
                text = "$streak Day Streak",
                fontSize = 14.sp,
                color = BarakahColors.GoldAccent,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun CurrentPrayerCard(
    prayer: PrayerTime,
    timeRemaining: String,
    progress: Float,
    onComplete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 20.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = BarakahColors.AccentGreen.copy(alpha = 0.5f)
            ),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = BarakahColors.CardBackground
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "CURRENT PRAYER",
                fontSize = 12.sp,
                color = BarakahColors.TextSecondary,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(16.dp))


            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(160.dp)
            ) {
                CircularProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.size(160.dp),
                    color = BarakahColors.AccentGreen,
                    strokeWidth = 12.dp,
                    trackColor = BarakahColors.LightGreen
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = prayer.name,
                        fontSize = 36.sp,
                        color = BarakahColors.TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = timeRemaining,
                        fontSize = 14.sp,
                        color = BarakahColors.TextSecondary,
                        fontWeight = FontWeight.Normal
                    )
                    Text(
                        text = "remaining",
                        fontSize = 12.sp,
                        color = BarakahColors.TextSecondary.copy(alpha = 0.7f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        BarakahColors.DarkGreen,
                        RoundedCornerShape(16.dp)
                    )
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TimeColumn("Start", prayer.startTime)

                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(40.dp)
                        .background(BarakahColors.AccentGreen)
                )

                TimeColumn("End", prayer.endTime)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Complete Button
            Button(
                onClick = onComplete,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (prayer.isCompleted)
                        BarakahColors.AccentGreen
                    else
                        BarakahColors.GoldAccent
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(
                    painter = if (prayer.isCompleted)
                        painterResource(R.drawable.outline_check_24)
                    else
                        painterResource(R.drawable.outline_star_24),
                    contentDescription = null,
                    tint = BarakahColors.DarkGreen
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (prayer.isCompleted) "COMPLETED ✓" else "MARK AS COMPLETED",
                    fontSize = 16.sp,
                    color = BarakahColors.DarkGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun TimeColumn(label: String, time: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = BarakahColors.TextSecondary,
            fontWeight = FontWeight.Normal
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = time,
            fontSize = 16.sp,
            color = BarakahColors.TextPrimary,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun RamadanTimesRow(iftarTime: String, sehriTime: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        RamadanTimeCard(
            label = "Iftar",
            time = iftarTime,
            icon = "🌙",
            modifier = Modifier.weight(1f)
        )
        RamadanTimeCard(
            label = "Sehri",
            time = sehriTime,
            icon = "☀️",
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun RamadanTimeCard(label: String, time: String, icon: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = BarakahColors.CardBackground
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = icon, fontSize = 28.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = label,
                fontSize = 14.sp,
                color = BarakahColors.TextSecondary,
                fontWeight = FontWeight.Normal
            )
            Text(
                text = time,
                fontSize = 18.sp,
                color = BarakahColors.TextPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun NextPrayerCard(prayer: PrayerTime) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = BarakahColors.SurfaceGlow
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "NEXT PRAYER",
                    fontSize = 10.sp,
                    color = BarakahColors.TextSecondary,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 1.5.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${prayer.name} at ${prayer.startTime}",
                    fontSize = 16.sp,
                    color = BarakahColors.TextPrimary,
                    fontWeight = FontWeight.Bold
                )
            }

            Icon(
                painter = painterResource(R.drawable.outline_keyboard_arrow_right_24),
                contentDescription = null,
                tint = BarakahColors.TextSecondary,
                modifier = Modifier.size(28.dp)
            )
        }
    }
}

@Composable
fun TodayProgressCard(completionRate: Int, prayers: List<PrayerTime>) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = BarakahColors.CardBackground
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Today's Progress",
                    fontSize = 18.sp,
                    color = BarakahColors.TextPrimary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "$completionRate%",
                    fontSize = 24.sp,
                    color = BarakahColors.GoldAccent,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Prayer List
            prayers.forEach { prayer ->
                PrayerListItem(prayer)
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
fun PrayerListItem(prayer: PrayerTime) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (prayer.isCurrentPrayer)
                    BarakahColors.AccentGreen.copy(alpha = 0.15f)
                else
                    Color.Transparent,
                RoundedCornerShape(8.dp)
            )
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(
                        if (prayer.isCompleted)
                            BarakahColors.AccentGreen
                        else
                            BarakahColors.LightGreen,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (prayer.isCompleted) {
                    Icon(
                        painter = painterResource(R.drawable.outline_check_24),
                        contentDescription = null,
                        tint = BarakahColors.TextPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Column {
                Text(
                    text = prayer.name,
                    fontSize = 16.sp,
                    color = BarakahColors.TextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = prayer.startTime,
                    fontSize = 12.sp,
                    color = BarakahColors.TextSecondary
                )
            }
        }

        if (prayer.isCurrentPrayer) {
            Text(
                text = "NOW",
                fontSize = 12.sp,
                color = BarakahColors.AccentGreen,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .background(
                        BarakahColors.AccentGreen.copy(alpha = 0.2f),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
fun LeaderboardPreviewCard(onNavigate: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onNavigate() },
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = BarakahColors.CardBackground
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    BarakahColors.GoldAccent,
                                    BarakahColors.SoftGold
                                )
                            ),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🏆",
                        fontSize = 24.sp
                    )
                }

                Column {
                    Text(
                        text = "Leaderboard",
                        fontSize = 18.sp,
                        color = BarakahColors.TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "See top performers",
                        fontSize = 12.sp,
                        color = BarakahColors.TextSecondary
                    )
                }
            }

            Icon(
                painter = painterResource(R.drawable.outline_keyboard_arrow_right_24),
                contentDescription = null,
                tint = BarakahColors.GoldAccent,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

