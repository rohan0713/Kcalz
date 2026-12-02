package com.social.kcalz.ui.dashboard.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.social.kcalz.data.model.MealItem
import com.social.kcalz.ui.theme.BlueMid
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.CreamSurface
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.TextMuted

@Composable
fun TodaysLogSection(
    meals: List<MealItem>,
    onViewAllClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Section Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today's log",
                color = NavyDark,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "View all",
                color = BlueMid,
                fontSize = 10.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.clickable { onViewAllClick() }
            )
        }

        // Logged Meal Items
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            meals.forEach { meal ->
                MealCard(meal = meal)
            }
        }
    }
}

@Composable
private fun MealCard(meal: MealItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(color = Color.White, shape = RoundedCornerShape(14.dp))
            .border(border = BorderStroke(0.5.dp, CreamBorder), shape = RoundedCornerShape(14.dp))
            .padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Food Icon Box
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(color = CreamSurface, shape = RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = meal.iconResId),
                contentDescription = meal.name,
                tint = BlueMid,
                modifier = Modifier.size(18.dp)
            )
        }

        // Meal details
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Text(
                text = meal.name,
                color = NavyDark,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = meal.category,
                color = TextMuted,
                fontSize = 9.sp,
                fontWeight = FontWeight.Normal
            )
        }

        // Energy (kcal)
        Column(
            horizontalAlignment = Alignment.End,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = "${meal.kcal}",
                color = NavyDark,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "kcal",
                color = TextMuted,
                fontSize = 8.sp,
                fontWeight = FontWeight.Normal
            )
        }
    }
}
