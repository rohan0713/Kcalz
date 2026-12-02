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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.ui.theme.BlueLight
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.KcalzTheme
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.NavyMuted
import com.social.kcalz.ui.theme.NavySurface
import com.social.kcalz.ui.theme.TextMuted

data class KazePersona(
    val id: String,
    val name: String,
    val tag: String,
    val quote: String,
)

val kazePersonas = listOf(
    KazePersona(
        id = "gen_z",
        name = "Gen Z bestie",
        tag = "Under 24",
        quote = "bro your macros today are actually elite fr fr",
    ),
    KazePersona(
        id = "diva",
        name = "Diva / savage queen",
        tag = "Under 24 · female",
        quote = "not you logging that cookie sis, we talked about this",
    ),
    KazePersona(
        id = "millennial",
        name = "Millennial friend",
        tag = "25–35 · your match",
        quote = "solid lunch, macros looking really balanced today",
    ),
    KazePersona(
        id = "mentor",
        name = "Wise mentor",
        tag = "35+",
        quote = "consistency over perfection. you're doing great.",
    ),
)

@Composable
fun KazeVibePickerScreen(
    modifier: Modifier = Modifier,
    onFinishSetup: () -> Unit = {},
    onBackClick: () -> Unit = {},
) {
    var selectedPersonaId by remember { mutableStateOf("millennial") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NavyBg)
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        // Navigation Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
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
                text = "FINAL TOUCH",
                color = TextMuted,
                fontSize = 9.sp,
                fontWeight = FontWeight.Normal,
                letterSpacing = 0.5.sp
            )
        }

        // Main Content
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Vibe Introduction
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(color = BluePrimary, shape = CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_bolt),
                        contentDescription = null,
                        tint = NavyDark,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Text(
                    text = "Same science. Your vibe.",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium
                )

                Text(
                    text = "Choose how Kaze talks to you. We’ve picked a match — you call the shots.",
                    color = BlueLight,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Normal,
                    lineHeight = 18.sp
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Personas List
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                kazePersonas.forEach { persona ->
                    val isSelected = selectedPersonaId == persona.id

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(color = NavySurface, shape = RoundedCornerShape(14.dp))
                            .border(
                                border = if (isSelected) BorderStroke(1.5.dp, BluePrimary) else BorderStroke(0.5.dp, NavyMuted),
                                shape = RoundedCornerShape(14.dp)
                            )
                            .clickable { selectedPersonaId = persona.id }
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = persona.name,
                                    color = Color.White,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                Text(
                                    text = persona.tag,
                                    color = TextMuted,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Normal
                                )
                            }

                            Text(
                                text = persona.quote,
                                color = BlueLight,
                                fontSize = 12.sp,
                                fontStyle = FontStyle.Italic,
                                lineHeight = 16.sp
                            )
                        }

                        // Selection Radio Control
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .border(
                                    width = if (isSelected) 5.dp else 1.5.dp,
                                    color = if (isSelected) BluePrimary else TextMuted,
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Footer Section
            Text(
                text = "Change your vibe anytime in Profile.",
                color = TextMuted,
                fontSize = 10.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = onFinishSetup,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BluePrimary,
                    contentColor = NavyDark
                )
            ) {
                Text(
                    text = "This is my Kaze",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun KazeVibePickerScreenPreview() {
    KcalzTheme {
        KazeVibePickerScreen()
    }
}
