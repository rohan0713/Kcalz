package com.social.kcalz.ui.groups

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.social.kcalz.ui.theme.BlueMid
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBg
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.CreamSurface
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.TextMuted

@Composable
fun GroupsScreen(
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
        // Header
        Text(
            text = "Community Groups",
            color = NavyDark,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        // Active Group Card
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
                    text = "ACTIVE CHALLENGE",
                    color = BluePrimary,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 0.5.sp
                )
                Text(
                    text = "14 MEMBERS",
                    color = TextMuted,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            Text(
                text = "October Clean Fuel Squad",
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Hit 130g+ protein daily & maintain a 7-day logging streak.",
                color = TextMuted,
                fontSize = 11.sp,
                fontWeight = FontWeight.Normal
            )
        }

        // Leaderboard Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.White, shape = RoundedCornerShape(14.dp))
                .border(width = 0.5.dp, color = CreamBorder, shape = RoundedCornerShape(14.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Leaderboard",
                color = NavyDark,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )

            LeaderboardRow(rank = "1", name = "Maya (You)", score = "12 day streak", isCurrentUser = true)
            LeaderboardRow(rank = "2", name = "Liam R.", score = "10 day streak", isCurrentUser = false)
            LeaderboardRow(rank = "3", name = "Sofia K.", score = "9 day streak", isCurrentUser = false)
        }
    }
}

@Composable
private fun LeaderboardRow(
    rank: String,
    name: String,
    score: String,
    isCurrentUser: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = if (isCurrentUser) CreamSurface else Color.Transparent,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .background(
                    color = if (isCurrentUser) BluePrimary else CreamBorder,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = rank,
                color = NavyDark,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = name,
            color = NavyDark,
            fontSize = 13.sp,
            fontWeight = if (isCurrentUser) FontWeight.Bold else FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = score,
            color = if (isCurrentUser) BlueMid else TextMuted,
            fontSize = 11.sp,
            fontWeight = FontWeight.Normal
        )
    }
}
