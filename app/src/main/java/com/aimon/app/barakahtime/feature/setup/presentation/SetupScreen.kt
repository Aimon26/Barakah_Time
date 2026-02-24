package com.aimon.app.barakahtime.feature.setup.presentation
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.aimon.app.barakahtime.feature.home.presentation.BarakahColors
import com.aimon.app.barakahtime.feature.home.presentation.IslamicPatternBackground
import com.aimon.app.barakahtime.ui.theme.BarakahTimeTheme


@Composable
fun SetupScreen(
    navController: NavController,
    viewModel: SetupViewModel= hiltViewModel()
) {
    var userName by remember { mutableStateOf("") }
    var enableNotifications by remember { mutableStateOf(false) }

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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Welcome to",
                fontSize = 20.sp,
                color = BarakahColors.TextSecondary,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Barakah Time",
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = BarakahColors.SoftGold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Let's set up your account",
                fontSize = 14.sp,
                color = BarakahColors.TextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(40.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = BarakahColors.CardBackground
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {
                    Text(
                        text = "Your Name",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = BarakahColors.TextPrimary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = userName,
                        onValueChange = { userName = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text(
                                "Enter your username",
                                color = BarakahColors.TextSecondary
                            )
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = BarakahColors.GoldAccent,
                            unfocusedBorderColor = BarakahColors.LightGreen,
                            focusedTextColor = BarakahColors.TextPrimary,
                            unfocusedTextColor = BarakahColors.TextPrimary,
                            cursorColor = BarakahColors.GoldAccent
                        ),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                BarakahColors.DarkGreen,
                                RoundedCornerShape(12.dp)
                            )
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Enable Notifications",
                            fontSize = 14.sp,
                            color = BarakahColors.TextPrimary
                        )

                        Switch(
                            checked = enableNotifications,
                            onCheckedChange = { enableNotifications = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = BarakahColors.GoldAccent,
                                checkedTrackColor = BarakahColors.GoldAccent.copy(alpha = 0.5f),
                                uncheckedThumbColor = BarakahColors.LightGreen,
                                uncheckedTrackColor = BarakahColors.LightGreen.copy(alpha = 0.5f)
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    viewModel.saveString(userName)
                    navController.navigate("home")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = userName.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BarakahColors.GoldAccent,
                    contentColor = BarakahColors.DarkGreen,
                    disabledContainerColor = BarakahColors.LightGreen,
                    disabledContentColor = BarakahColors.TextSecondary
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    text = "Get Started",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SetupScreenPreview() {
    BarakahTimeTheme {
        SetupScreen(
            navController = rememberNavController(),
        )
    }
}