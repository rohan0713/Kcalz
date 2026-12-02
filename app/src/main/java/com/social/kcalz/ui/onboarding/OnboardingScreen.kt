package com.social.kcalz.ui.onboarding

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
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
import kotlinx.coroutines.launch

data class OnboardingPageData(
    val stepNumber: String,
    val stepTitle: String,
    val headline: String,
    val description: String,
    val tags: List<String>,
    val imageResId: Int,
    val buttonText: String,
)

val onboardingPages = listOf(
    OnboardingPageData(
        stepNumber = "01",
        stepTitle = "LESS TYPING. MORE LIVING.",
        headline = "Snap. Describe. Log.",
        description = "Point your camera. Tell Kaze what’s on your plate. Get calories and macros, without the maths.",
        tags = listOf("Camera-ready", "Macro-smart"),
        imageResId = R.drawable.img_onboarding_1,
        buttonText = "Next",
    ),
    OnboardingPageData(
        stepNumber = "02",
        stepTitle = "BETTER TOGETHER.",
        headline = "Squad up. Stay fuelled.",
        description = "One squad. One meal plan. Share your logs, keep the streak alive and make consistency a team sport.",
        tags = listOf("Shared plans", "Real accountability"),
        imageResId = R.drawable.img_onboarding_2,
        buttonText = "Next",
    ),
    OnboardingPageData(
        stepNumber = "03",
        stepTitle = "YOUR NUMBERS. DECODED.",
        headline = "Meet Kaze, your AI",
        description = "Your personal dietician, on your wavelength. Real-time nutrition advice that fits your goals and your life.",
        tags = listOf("Your vibe", "Your game plan"),
        imageResId = R.drawable.img_onboarding_3,
        buttonText = "Start with Kaze",
    ),
)

@Composable
fun OnboardingScreen(
    modifier: Modifier = Modifier,
    onFinishOnboarding: () -> Unit = {},
) {
    val pagerState = rememberPagerState(pageCount = { onboardingPages.size })
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(NavyBg)
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Top Navigation Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "kcalz.",
                    color = BluePrimary,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                if (pagerState.currentPage < onboardingPages.size - 1) {
                    Text(
                        text = "Skip",
                        color = BlueLight,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Normal,
                        modifier = Modifier.clickable { onFinishOnboarding() }
                    )
                }
            }

            // Pager Content
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) { pageIndex ->
                OnboardingPageContent(
                    page = onboardingPages[pageIndex],
                    modifier = Modifier.fillMaxSize()
                )
            }

            // Bottom Actions (Animated Dots + Next/Action Button)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Animated Dots Indicator
                AnimatedPageDots(
                    pageCount = onboardingPages.size,
                    currentPage = pagerState.currentPage,
                    onDotClick = { targetIndex ->
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(targetIndex)
                        }
                    }
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Primary Button
                val currentButtonText = onboardingPages[pagerState.currentPage].buttonText
                Button(
                    onClick = {
                        if (pagerState.currentPage < onboardingPages.size - 1) {
                            coroutineScope.launch {
                                pagerState.animateScrollToPage(pagerState.currentPage + 1)
                            }
                        } else {
                            onFinishOnboarding()
                        }
                    },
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
                        text = currentButtonText,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun OnboardingPageContent(
    page: OnboardingPageData,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        // Illustration
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = page.imageResId),
                contentDescription = page.headline,
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Metadata Chip
        Box(
            modifier = Modifier
                .background(
                    color = NavySurface,
                    shape = RoundedCornerShape(5.dp)
                )
                .padding(horizontal = 7.dp, vertical = 4.dp)
        ) {
            Text(
                text = "${page.stepNumber} / ${page.stepTitle}",
                color = BlueLight,
                fontSize = 9.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.54.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Headline
        Text(
            text = page.headline,
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = (-1).sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Description
        Text(
            text = page.description,
            color = BlueLight,
            fontSize = 13.sp,
            fontWeight = FontWeight.Normal,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Feature markers / Tag chips
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            page.tags.forEach { tag ->
                Box(
                    modifier = Modifier
                        .background(
                            color = NavySurface,
                            shape = RoundedCornerShape(5.dp)
                        )
                        .padding(horizontal = 7.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = tag,
                        color = BlueLight,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 0.54.sp
                    )
                }
            }
        }
    }
}

@Composable
fun AnimatedPageDots(
    pageCount: Int,
    currentPage: Int,
    onDotClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        for (i in 0 until pageCount) {
            val isSelected = i == currentPage

            val width by animateDpAsState(
                targetValue = if (isSelected) 22.dp else 6.dp,
                animationSpec = tween(
                    durationMillis = 300,
                    easing = FastOutSlowInEasing
                ),
                label = "dotWidth_$i"
            )

            val color by animateColorAsState(
                targetValue = if (isSelected) BluePrimary else NavyMuted,
                animationSpec = tween(
                    durationMillis = 300,
                    easing = FastOutSlowInEasing
                ),
                label = "dotColor_$i"
            )

            Box(
                modifier = Modifier
                    .width(width)
                    .height(6.dp)
                    .clip(CircleShape)
                    .background(color)
                    .clickable { onDotClick(i) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OnboardingScreenPreview() {
    KcalzTheme {
        OnboardingScreen()
    }
}
