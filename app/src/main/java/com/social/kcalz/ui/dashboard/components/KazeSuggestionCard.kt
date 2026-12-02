package com.social.kcalz.ui.dashboard.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.data.model.KazeRecommendation
import com.social.kcalz.ui.theme.BlueLight
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.NavySurface

@Composable
fun KazeSuggestionCard(
    recommendation: KazeRecommendation,
    onCardClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val borderPrimary = BluePrimary

    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = NavySurface, shape = RoundedCornerShape(10.dp))
            .drawWithContent {
                drawContent()
                // Left Accent Border
                drawRect(
                    color = borderPrimary,
                    topLeft = Offset.Zero,
                    size = Size(width = 3.dp.toPx(), height = size.height)
                )
            }
            .clickable { onCardClick() }
            .padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Kaze Avatar Icon
        Box(
            modifier = Modifier
                .size(26.dp)
                .background(color = BluePrimary, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_bolt),
                contentDescription = null,
                tint = NavyDark,
                modifier = Modifier.size(14.dp)
            )
        }

        // Recommendation Text
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = recommendation.tagLine,
                color = BluePrimary,
                fontSize = 9.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.5.sp
            )
            Text(
                text = recommendation.suggestion,
                color = BlueLight,
                fontSize = 11.sp,
                fontWeight = FontWeight.Normal
            )
        }

        // Chevron Right Icon
        Icon(
            painter = painterResource(id = R.drawable.ic_chevron_right),
            contentDescription = "Details",
            tint = BluePrimary,
            modifier = Modifier.size(16.dp)
        )
    }
}
