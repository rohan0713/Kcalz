package com.social.kcalz.ui.dashboard.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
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
import com.social.kcalz.data.model.UserProfile
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.TextMuted

@Composable
fun GreetingHeader(
    userProfile: UserProfile,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // User Avatar Circle
        Box(
            modifier = Modifier
                .size(34.dp)
                .background(color = BluePrimary.copy(alpha = 0.2f), shape = CircleShape)
                .border(width = 0.5.dp, color = CreamBorder, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = userProfile.name.take(1),
                color = NavyDark,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Greeting Info
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = "Let’s fuel up, ${userProfile.name}.",
                color = NavyDark,
                fontSize = 17.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = userProfile.greetingDateText,
                color = TextMuted,
                fontSize = 9.sp,
                fontWeight = FontWeight.Normal
            )
        }

        // Streak Flame Badge
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_flame),
                contentDescription = "Streak",
                tint = Color.Unspecified,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "${userProfile.streakDays}",
                color = NavyDark,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
