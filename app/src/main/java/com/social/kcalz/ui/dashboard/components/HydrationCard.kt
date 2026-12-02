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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import com.social.kcalz.data.model.HydrationData
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.CreamSurface
import com.social.kcalz.ui.theme.NavyDark

@Composable
fun HydrationCard(
    hydrationData: HydrationData,
    onAddWaterClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(color = Color.White, shape = RoundedCornerShape(14.dp))
            .border(border = BorderStroke(0.5.dp, CreamBorder), shape = RoundedCornerShape(14.dp))
            .padding(10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(
                text = "Hydration, ${hydrationData.consumedGlasses} of ${hydrationData.targetGlasses} glasses",
                color = NavyDark,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium
            )

            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                repeat(hydrationData.targetGlasses) { index ->
                    val isFilled = index < hydrationData.consumedGlasses
                    Box(
                        modifier = Modifier
                            .width(14.dp)
                            .height(5.dp)
                            .background(
                                color = if (isFilled) BluePrimary else CreamBorder,
                                shape = RoundedCornerShape(999.dp)
                            )
                    )
                }
            }
        }

        // Add Water Button
        Box(
            modifier = Modifier
                .size(30.dp)
                .background(color = CreamSurface, shape = RoundedCornerShape(8.dp))
                .clickable { onAddWaterClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_plus),
                contentDescription = "Add water",
                tint = BluePrimary,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}
