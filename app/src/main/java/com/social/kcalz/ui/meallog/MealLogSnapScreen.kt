package com.social.kcalz.ui.meallog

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.ui.theme.BlueLight
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.NavySurface
import com.social.kcalz.ui.theme.TextMuted

@Composable
fun MealLogSnapScreen(
    onBackClick: () -> Unit,
    onSwitchToManual: () -> Unit,
    onMealLoggedSuccess: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MealLogViewModel = remember { MealLogViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(uiState.isLoggedSuccess) {
        if (uiState.isLoggedSuccess) {
            onMealLoggedSuccess()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NavyBg)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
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
                tint = Color.White,
                modifier = Modifier
                    .size(20.dp)
                    .clickable { onBackClick() }
            )

            Text(
                text = "AI MEAL SNAP",
                color = BlueLight,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            )

            Icon(
                painter = painterResource(id = R.drawable.ic_sparkles),
                contentDescription = null,
                tint = BluePrimary,
                modifier = Modifier.size(20.dp)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp)
                .background(color = NavySurface, shape = RoundedCornerShape(10.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(34.dp)
                    .background(color = BluePrimary, shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Camera / Snap",
                    color = NavyDark,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(34.dp)
                    .clickable { onSwitchToManual() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Manual Input",
                    color = TextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(320.dp)
                    .background(color = NavySurface, shape = RoundedCornerShape(20.dp))
                    .border(border = BorderStroke(1.dp, BluePrimary.copy(alpha = 0.4f)), shape = RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (uiState.isAnalyzing) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CircularProgressIndicator(color = BluePrimary, modifier = Modifier.size(36.dp))
                        Text(
                            text = "Analyzing macros with Kaze AI...",
                            color = BlueLight,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                } else if (uiState.snapResult == null) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_camera),
                            contentDescription = null,
                            tint = BluePrimary,
                            modifier = Modifier.size(40.dp)
                        )
                        Text(
                            text = "Point camera at your meal or upload photo",
                            color = BlueLight,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal
                        )
                    }
                } else {
                    val result = uiState.snapResult!!
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.SpaceBetween,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "DETECTED MEAL", color = TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                            Text(text = "✨ 94% Match", color = BluePrimary, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = result.foodName,
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${result.estimatedKcal} kcal · ${result.protein}g P · ${result.carbs}g C · ${result.fats}g F",
                                color = BlueLight,
                                fontSize = 12.sp
                            )
                        }

                        Button(
                            onClick = { viewModel.onConfirmSnapLog() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(42.dp),
                            shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = BluePrimary, contentColor = NavyDark)
                        ) {
                            Text(text = "Confirm & Log Meal", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(color = NavySurface, shape = CircleShape)
                    .border(width = 0.5.dp, color = BluePrimary, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_image),
                    contentDescription = "Gallery",
                    tint = BlueLight,
                    modifier = Modifier.size(20.dp)
                )
            }

            Box(
                modifier = Modifier
                    .size(68.dp)
                    .background(color = BluePrimary, shape = CircleShape)
                    .clickable { viewModel.onSnapPhoto() },
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .background(color = NavyDark, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(color = BluePrimary, shape = CircleShape)
                    )
                }
            }

            Spacer(modifier = Modifier.size(44.dp))
        }
    }
}
