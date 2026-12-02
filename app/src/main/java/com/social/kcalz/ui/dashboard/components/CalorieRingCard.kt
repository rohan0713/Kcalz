package com.social.kcalz.ui.dashboard.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.data.model.DailyFuel
import com.social.kcalz.data.model.MacroNutrient
import com.social.kcalz.ui.theme.BlueLight
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyMuted
import com.social.kcalz.ui.theme.NavySurface
import com.social.kcalz.ui.theme.TextMuted

@Composable
fun CalorieRingCard(
    dailyFuel: DailyFuel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(color = NavyBg, shape = RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Header Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "TODAY'S FUEL",
                color = BlueLight,
                fontSize = 9.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.5.sp
            )
            Text(
                text = "MON, 12 OCT",
                color = TextMuted,
                fontSize = 9.sp,
                fontWeight = FontWeight.Normal
            )
        }

        // Calorie Ring Balance Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Calorie Ring Chart
            Box(
                modifier = Modifier.size(120.dp),
                contentAlignment = Alignment.Center
            ) {
                val strokeWidth = 10.dp
                val trackColor = NavyMuted
                val progressColor = BluePrimary
                val progress = dailyFuel.progressPercentage

                Canvas(modifier = Modifier.size(120.dp)) {
                    val strokePx = strokeWidth.toPx()

                    // Background Track
                    drawArc(
                        color = trackColor,
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        style = Stroke(width = strokePx, cap = StrokeCap.Round)
                    )

                    // Progress Arc
                    drawArc(
                        color = progressColor,
                        startAngle = -90f,
                        sweepAngle = 360f * progress,
                        useCenter = false,
                        style = Stroke(width = strokePx, cap = StrokeCap.Round)
                    )
                }

                // Center Text Inside Ring
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = "${dailyFuel.remainingKcal}",
                        color = Color.White,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = (-1).sp
                    )
                    Text(
                        text = "kcal left",
                        color = BlueLight,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }

            // Consumed & Target Totals
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Consumed
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "CONSUMED",
                        color = TextMuted,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Normal
                    )
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(fontSize = 22.sp, fontWeight = FontWeight.Medium, color = Color.White)) {
                                append("${dailyFuel.consumedKcal} ")
                            }
                            withStyle(SpanStyle(fontSize = 10.sp, fontWeight = FontWeight.Normal, color = BlueLight)) {
                                append("kcal")
                            }
                        }
                    )
                }

                // Target
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "DAILY TARGET",
                        color = TextMuted,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Normal
                    )
                    Text(
                        text = "${dailyFuel.targetKcal} kcal",
                        color = BlueLight,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Normal
                    )
                }
            }
        }

        // Macro Breakdown Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            MacroPill(macro = dailyFuel.protein, modifier = Modifier.weight(1f))
            MacroPill(macro = dailyFuel.carbs, modifier = Modifier.weight(1f))
            MacroPill(macro = dailyFuel.fats, modifier = Modifier.weight(1f))
        }

        // Target Progress Bar
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "${(dailyFuel.progressPercentage * 100).toInt()}% of daily target",
                    color = TextMuted,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Normal
                )
                Text(
                    text = "Looking balanced",
                    color = BlueLight,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(color = NavyMuted, shape = RoundedCornerShape(999.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(dailyFuel.progressPercentage)
                        .height(3.dp)
                        .background(color = BluePrimary, shape = RoundedCornerShape(999.dp))
                )
            }
        }
    }
}

@Composable
private fun MacroPill(
    macro: MacroNutrient,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(color = NavySurface, shape = RoundedCornerShape(8.dp))
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        Text(
            text = macro.name,
            color = TextMuted,
            fontSize = 8.sp,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = "${macro.consumed} / ${macro.target}${macro.unit}",
            color = BlueLight,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
