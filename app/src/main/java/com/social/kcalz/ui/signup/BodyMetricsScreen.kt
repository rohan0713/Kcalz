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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.ui.login.CustomInputField
import com.social.kcalz.ui.theme.BlueLight
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBg
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.CreamSurface
import com.social.kcalz.ui.theme.KcalzTheme
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.NavySurface
import com.social.kcalz.ui.theme.TextMuted
import com.social.kcalz.ui.theme.TextSecondary

@Composable
fun BodyMetricsScreen(
    modifier: Modifier = Modifier,
    onContinue: () -> Unit = {},
    onBackClick: () -> Unit = {},
) {
    var isMetric by remember { mutableStateOf(true) }
    var height by remember { mutableStateOf("168") }
    var weight by remember { mutableStateOf("72.4") }
    var targetWeight by remember { mutableStateOf("66.0") }
    var selectedActivity by remember { mutableStateOf("Moderate") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBg),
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
                    text = "SETUP / 03",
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
                    text = "Your stats",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "The starting line for your personalised plan.",
                    color = BlueLight,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Progress Bar (All 3 Active)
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
                            .background(BluePrimary, shape = RoundedCornerShape(999.dp))
                    )
                }
            }
        }

        // Scrollable Main Body Form
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Unit System Selector Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "MEASUREMENTS",
                    color = TextSecondary,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Medium
                )

                // Metric / Imperial toggle
                Row(
                    modifier = Modifier.width(130.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                color = if (isMetric) CreamSurface else Color.White,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .border(
                                border = if (isMetric) BorderStroke(1.5.dp, BluePrimary) else BorderStroke(0.5.dp, CreamBorder),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clickable { isMetric = true }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Metric",
                            color = if (isMetric) NavyDark else TextSecondary,
                            fontSize = 10.sp,
                            fontWeight = if (isMetric) FontWeight.Bold else FontWeight.Normal
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                color = if (!isMetric) CreamSurface else Color.White,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .border(
                                border = if (!isMetric) BorderStroke(1.5.dp, BluePrimary) else BorderStroke(0.5.dp, CreamBorder),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .clickable { isMetric = false }
                            .padding(vertical = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Imperial",
                            color = if (!isMetric) NavyDark else TextSecondary,
                            fontSize = 10.sp,
                            fontWeight = if (!isMetric) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                }
            }

            // Height & Weight Inputs
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Height
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Height", color = TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                    CustomInputField(
                        value = height,
                        onValueChange = { height = it },
                        placeholder = "Height",
                        leadingIconId = R.drawable.ic_ruler,
                        trailingContent = {
                            Text(if (isMetric) "cm" else "in", color = TextSecondary, fontSize = 11.sp)
                        }
                    )
                }

                // Weight
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("Weight", color = TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                    CustomInputField(
                        value = weight,
                        onValueChange = { weight = it },
                        placeholder = "Weight",
                        leadingIconId = R.drawable.ic_scale,
                        trailingContent = {
                            Text(if (isMetric) "kg" else "lbs", color = TextSecondary, fontSize = 11.sp)
                        }
                    )
                }
            }

            // Target Weight
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Target weight", color = TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                CustomInputField(
                    value = targetWeight,
                    onValueChange = { targetWeight = it },
                    placeholder = "Target weight",
                    leadingIconId = R.drawable.ic_target,
                    trailingContent = {
                        Text(if (isMetric) "kg" else "lbs", color = TextSecondary, fontSize = 11.sp)
                    }
                )
            }

            // Activity level
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Activity level", color = TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf("Low", "Light", "Moderate", "High").forEach { activity ->
                        val isSelected = selectedActivity == activity
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    color = if (isSelected) CreamSurface else Color.White,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .border(
                                    border = if (isSelected) BorderStroke(1.5.dp, BluePrimary) else BorderStroke(0.5.dp, CreamBorder),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedActivity = activity }
                                .padding(vertical = 9.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = activity,
                                color = if (isSelected) NavyDark else TextSecondary,
                                fontSize = 10.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }

                Text(
                    text = "Moderate · Training 3–4 times a week",
                    color = TextMuted,
                    fontSize = 10.sp
                )
            }

            // Calculated Nutrition Target Card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = NavyBg, shape = RoundedCornerShape(14.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "KAZE'S GAME PLAN",
                    color = BluePrimary,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.54.sp
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(24.dp)
                ) {
                    // Calorie target
                    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(
                            text = "2,100",
                            color = Color.White,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-1).sp
                        )
                        Text(
                            text = "kcal / day",
                            color = BlueLight,
                            fontSize = 10.sp
                        )
                    }

                    // Protein target
                    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text(
                            text = "140g",
                            color = Color.White,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-1).sp
                        )
                        Text(
                            text = "protein / day",
                            color = BlueLight,
                            fontSize = 10.sp
                        )
                    }
                }

                Text(
                    text = "Steady pace · ~0.4 kg per week · Review every 2 weeks",
                    color = TextMuted,
                    fontSize = 10.sp
                )
            }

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
                        text = "A small deficit, plenty of protein. Let’s protect your strength while we work towards $targetWeight kg.",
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
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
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
                    text = "Meet your Kaze",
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
fun BodyMetricsScreenPreview() {
    KcalzTheme {
        BodyMetricsScreen()
    }
}
