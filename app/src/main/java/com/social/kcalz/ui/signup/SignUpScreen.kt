package com.social.kcalz.ui.signup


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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.ui.login.CustomInputField
import com.social.kcalz.ui.theme.BlueLight
import com.social.kcalz.ui.theme.BlueMid
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBg

import com.social.kcalz.ui.theme.CreamSurface
import com.social.kcalz.ui.theme.KcalzTheme
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.NavyMuted
import com.social.kcalz.ui.theme.TextMuted
import com.social.kcalz.ui.theme.TextSecondary

@Composable
fun SignUpScreen(
    modifier: Modifier = Modifier,
    onContinue: () -> Unit = {},
    onLoginClick: () -> Unit = {},
    onBackClick: () -> Unit = {},
) {
    var fullName by remember { mutableStateOf("Maya Chen") }
    var email by remember { mutableStateOf("maya.chen@email.com") }
    var password by remember { mutableStateOf("••••••••••••") }
    var dob by remember { mutableStateOf("18 May 1999") }
    var selectedGender by remember { mutableStateOf("Female") }
    var isPasswordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBg)
    ) {
        // Dark Header Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(NavyBg)
                .statusBarsPadding()
                .padding(bottom = 20.dp)
        ) {
            // Header Controls
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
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
                    text = "SETUP / 01",
                    color = TextMuted,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Normal,
                    letterSpacing = 0.5.sp
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Page Introduction
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Make it personal.",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "First, the basics. Then, your game plan.",
                    color = BlueLight,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Progress Bar (Segment 1 Active)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(BluePrimary, shape = RoundedCornerShape(999.dp))
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(NavyMuted, shape = RoundedCornerShape(999.dp))
                    )
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(NavyMuted, shape = RoundedCornerShape(999.dp))
                    )
                }
            }
        }

        // Main Body Form
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Full name
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Full name", color = TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                CustomInputField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    placeholder = "Full name",
                    leadingIconId = R.drawable.ic_user
                )
            }

            // Email
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Email", color = TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                CustomInputField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = "Email",
                    leadingIconId = R.drawable.ic_mail
                )
            }

            // Password
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Password", color = TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                CustomInputField(
                    value = password,
                    onValueChange = { password = it },
                    placeholder = "Password",
                    leadingIconId = R.drawable.ic_lock,
                    visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingContent = {
                        Text(
                            text = if (isPasswordVisible) "Hide" else "Show",
                            color = TextSecondary,
                            fontSize = 11.sp,
                            modifier = Modifier.clickable { isPasswordVisible = !isPasswordVisible }
                        )
                    }
                )
                Text(
                    text = "At least 8 characters. Make it a strong one.",
                    color = TextMuted,
                    fontSize = 9.sp
                )
            }

            // Date of birth
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Date of birth", color = TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                CustomInputField(
                    value = dob,
                    onValueChange = { dob = it },
                    placeholder = "Date of birth",
                    leadingIconId = R.drawable.ic_calendar,
                    trailingContent = {
                        Text(text = "⌄", color = TextSecondary, fontSize = 11.sp)
                    }
                )
            }

            // Gender Selection
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Gender", color = TextSecondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf("Female", "Male", "Other").forEach { genderOption ->
                        val isSelected = selectedGender == genderOption
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    color = if (isSelected) CreamSurface else Color.White,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedGender = genderOption }
                                .padding(vertical = 9.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = genderOption,
                                color = if (isSelected) NavyDark else TextSecondary,
                                fontSize = 10.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    }
                }
                Text(
                    text = "Used to personalise your nutrition targets.",
                    color = TextMuted,
                    fontSize = 9.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Action Button
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = NavyBg,
                    contentColor = BluePrimary
                )
            ) {
                Text("Continue", fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }

            Text(
                text = "By continuing, you agree to our Terms and Privacy Policy.",
                color = TextMuted,
                fontSize = 9.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Already on the squad? ", color = TextSecondary, fontSize = 10.sp)
                Text(
                    text = "Log in",
                    color = BlueMid,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onLoginClick() }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignUpScreenPreview() {
    KcalzTheme {
        SignUpScreen()
    }
}
