package com.social.kcalz.ui.dashboard.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark

@Composable
fun QuickActionsRow(
    onLogMealClick: () -> Unit,
    onAskKazeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Log Meal Button (Primary Dark)
        Row(
            modifier = Modifier
                .weight(1f)
                .height(44.dp)
                .background(color = NavyBg, shape = RoundedCornerShape(10.dp))
                .clickable { onLogMealClick() }
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_plus),
                contentDescription = null,
                tint = BluePrimary,
                modifier = Modifier.size(17.dp)
            )
            Row(modifier = Modifier.padding(start = 8.dp)) {
                Text(
                    text = "Log meal",
                    color = BluePrimary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        // Ask Kaze Button (Secondary White)
        Row(
            modifier = Modifier
                .weight(1f)
                .height(44.dp)
                .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                .border(border = BorderStroke(0.5.dp, CreamBorder), shape = RoundedCornerShape(10.dp))
                .clickable { onAskKazeClick() }
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_bolt),
                contentDescription = null,
                tint = NavyDark,
                modifier = Modifier.size(17.dp)
            )
            Row(modifier = Modifier.padding(start = 8.dp)) {
                Text(
                    text = "Ask Kaze",
                    color = NavyDark,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
