package com.social.kcalz.ui.signup

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.ui.theme.BlueLight
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBg
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.CreamSurface
import com.social.kcalz.ui.theme.KcalzTheme
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.NavyMuted
import com.social.kcalz.ui.theme.NavySurface
import com.social.kcalz.ui.theme.TextMuted
import com.social.kcalz.ui.theme.TextSecondary

data class GoalOption(
    val id: String,
    val title: String,
    val subtitle: String,
    val iconResId: Int,
)

val goalOptions = listOf(
    GoalOption(
        id = "weight_loss",
        title = "Weight loss",
        subtitle = "A sustainable deficit. More energy, less guesswork.",
        iconResId = R.drawable.ic_scale,
    ),
    GoalOption(
        id = "muscle_gain",
        title = "Muscle gain",
        subtitle = "Fuel your training. Build strength with a smart surplus.",
        iconResId = R.drawable.ic_barbell,
    ),
    GoalOption(
        id = "healthy_lifestyle",
        title = "Healthy lifestyle",
        subtitle = "Eat balanced. Feel strong. Keep your numbers steady.",
        iconResId = R.drawable.ic_heart_monitor,
    ),
)

@Composable
fun GoalSetupScreen(
    modifier: Modifier = Modifier,
    onContinue: () -> Unit = {},
    onBackClick: () -> Unit = {},
) {
    var selectedGoalId by remember { mutableStateOf("weight_loss") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBg)
    ) {
        // Dark Header Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(NavyBg)
                .statusBarsPadding()
                .padding(bottom = 20.dp)
        ) {
            // Header Controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_left),
                    contentDescription = "Back",
                    tint = BlueLight,
                    modifier = Modifier
                        .size(20.dp)
                        .clickable { onBackClick() }
                )

                Text(
                    text = "SETUP / 02",
                    color = TextMuted,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = 0.5.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Page Introduction
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Your mission",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Pick a direction. Kaze will handle the numbers.",
                    color = BlueLight,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Progress Bar (Segments 1 & 2 Active)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(BluePrimary, shape = RoundedCornerShape(999.dp))
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(BluePrimary, shape = RoundedCornerShape(999.dp))
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(NavyMuted, shape = RoundedCornerShape(999.dp))
                    )
                }
            }
        }

        // Scrollable Main Body Options
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            goalOptions.forEach { option ->
                val isSelected = selectedGoalId == option.id

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = if (isSelected) CreamSurface else Color.White,
                            shape = RoundedCornerShape(14.dp)
                        )
                        .border(
                            border = if (isSelected) BorderStroke(1.5.dp, BluePrimary) else BorderStroke(0.5.dp, CreamBorder),
                            shape = RoundedCornerShape(14.dp)
                        )
                        .clickable { selectedGoalId = option.id }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Goal Icon
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(
                                color = CreamBg,
                                shape = RoundedCornerShape(10.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = option.iconResId),
                            contentDescription = null,
                            tint = Color(0xFF0EA5E9),
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    // Goal Description
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = option.title,
                            color = NavyDark,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium
                        )

                        Text(
                            text = option.subtitle,
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            lineHeight = 16.sp
                        )
                    }

                    // Selection Radio Control
                    Box(
                        modifier = Modifier
                            .size(17.dp)
                            .border(
                                width = if (isSelected) 5.dp else 1.5.dp,
                                color = if (isSelected) BluePrimary else CreamBorder,
                                shape = CircleShape
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Kaze Guidance Bubble
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp))
                    .background(NavySurface)
                    .border(
                        border = BorderStroke(2.dp, BluePrimary),
                        shape = RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp)
                    )
                    .padding(12.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_bolt),
                            contentDescription = null,
                            tint = BluePrimary,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = "Kaze says",
                            color = BluePrimary,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Medium,
                            letterSpacing = 0.54.sp
                        )
                    }

                    Text(
                        text = "No crash diets here. We’ll build a target you can actually stick to.",
                        color = BlueLight,
                        fontSize = 12.sp,
                        fontStyle = FontStyle.Italic,
                        lineHeight = 16.sp
                    )
                }
            }
        }

        // Fixed Bottom Footer Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(CreamBg)
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "You can change your mission anytime.",
                color = TextSecondary,
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NavyBg,
                    contentColor = BluePrimary
                )
            ) {
                Text(
                    text = "Continue",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = BluePrimary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GoalSetupScreenPreview() {
    KcalzTheme {
        GoalSetupScreen()
    }
}
