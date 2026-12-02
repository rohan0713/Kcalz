package com.social.kcalz.ui.progress

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.ui.theme.BlueLight
import com.social.kcalz.ui.theme.BlueMid
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBg
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.NavySurface
import com.social.kcalz.ui.theme.TextMuted

@Composable
fun ProgressScreen(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBg)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Top Header
        Text(
            text = "Your Progress",
            color = NavyDark,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        // Weekly Summary Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = NavyBg, shape = RoundedCornerShape(20.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "THIS WEEK'S AVERAGES",
                    color = BlueLight,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.5.sp
                )
                Text(
                    text = "7-DAY WINDOW",
                    color = TextMuted,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                MetricSummaryTile(
                    title = "Avg Calories",
                    value = "1,940",
                    unit = "kcal/day",
                    modifier = Modifier.weight(1f)
                )
                MetricSummaryTile(
                    title = "Avg Protein",
                    value = "132",
                    unit = "g/day",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Weight Trend Card
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.White, shape = RoundedCornerShape(14.dp))
                .border(width = 0.5.dp, color = CreamBorder, shape = RoundedCornerShape(14.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_scale),
                        contentDescription = null,
                        tint = BlueMid,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "Weight Trend",
                        color = NavyDark,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                Text(
                    text = "-1.4 kg this month",
                    color = BluePrimary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Weight stat row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Current: 64.2 kg", color = NavyDark, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                Text(text = "Target: 62.0 kg", color = TextMuted, fontSize = 13.sp, fontWeight = FontWeight.Normal)
            }
        }
    }
}

@Composable
private fun MetricSummaryTile(
    title: String,
    value: String,
    unit: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(color = NavySurface, shape = RoundedCornerShape(10.dp))
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(text = title, color = TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Normal)
        Text(text = value, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(text = unit, color = BlueLight, fontSize = 9.sp, fontWeight = FontWeight.Normal)
    }
}
