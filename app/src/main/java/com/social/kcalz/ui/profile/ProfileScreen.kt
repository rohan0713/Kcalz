package com.social.kcalz.ui.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.data.model.UserProfile
import com.social.kcalz.ui.signup.kazePersonas
import com.social.kcalz.ui.theme.BlueLight
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBg
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.NavyMuted
import com.social.kcalz.ui.theme.NavySurface
import com.social.kcalz.ui.theme.TextMuted

@Composable
fun ProfileScreen(
    userProfile: UserProfile,
    onSelectVibe: (String) -> Unit,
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
            text = "Profile",
            color = NavyDark,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        // User Profile Summary Card
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = NavyBg, shape = RoundedCornerShape(20.dp))
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(color = BluePrimary.copy(alpha = 0.2f), shape = CircleShape)
                    .border(width = 1.dp, color = BluePrimary, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = userProfile.name.take(1),
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = userProfile.name,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Goal: Maintain & Build Muscle",
                    color = BlueLight,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Normal
                )
            }
        }

        // Kaze Vibe Picker Section in Profile
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = NavyBg, shape = RoundedCornerShape(20.dp))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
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

                Text(
                    text = "KAZE VIBE PERSONA",
                    color = BlueLight,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            }

            Text(
                text = "Select your AI persona response style anytime.",
                color = TextMuted,
                fontSize = 11.sp
            )

            // Vibe selection tiles
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                kazePersonas.forEach { persona ->
                    val isSelected = userProfile.selectedVibeId == persona.id

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(color = NavySurface, shape = RoundedCornerShape(12.dp))
                            .border(
                                border = if (isSelected) BorderStroke(1.5.dp, BluePrimary) else BorderStroke(0.5.dp, NavyMuted),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { onSelectVibe(persona.id) }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = persona.name,
                                color = Color.White,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = persona.quote,
                                color = BlueLight,
                                fontSize = 10.sp,
                                fontStyle = FontStyle.Italic
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .border(
                                    width = if (isSelected) 4.dp else 1.5.dp,
                                    color = if (isSelected) BluePrimary else TextMuted,
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }
        }
    }
}
