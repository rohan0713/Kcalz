package com.social.kcalz.ui.meallog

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.social.kcalz.R
import com.social.kcalz.ui.theme.BluePrimary
import com.social.kcalz.ui.theme.CreamBg
import com.social.kcalz.ui.theme.CreamBorder
import com.social.kcalz.ui.theme.CreamSurface
import com.social.kcalz.ui.theme.NavyBg
import com.social.kcalz.ui.theme.NavyDark
import com.social.kcalz.ui.theme.TextMuted
import com.social.kcalz.ui.theme.TextSecondary

@Composable
fun MealLogManualScreen(
    onBackClick: () -> Unit,
    onSwitchToSnap: () -> Unit,
    onMealLoggedSuccess: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MealLogViewModel = remember { MealLogViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()

    var mealName by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("Lunch") }
    var caloriesText by remember { mutableStateOf("520") }
    var proteinText by remember { mutableStateOf("38") }
    var carbsText by remember { mutableStateOf("52") }
    var fatsText by remember { mutableStateOf("16") }

    LaunchedEffect(uiState.isLoggedSuccess) {
        if (uiState.isLoggedSuccess) {
            onMealLoggedSuccess()
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CreamBg)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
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
                tint = NavyDark,
                modifier = Modifier
                    .size(20.dp)
                    .clickable { onBackClick() }
            )

            Text(
                text = "LOG MEAL",
                color = NavyDark,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            )

            Spacer(modifier = Modifier.size(20.dp))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 8.dp)
                .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                .border(border = BorderStroke(0.5.dp, CreamBorder), shape = RoundedCornerShape(10.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(34.dp)
                    .clickable { onSwitchToSnap() },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Camera / Snap",
                    color = TextMuted,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(34.dp)
                    .background(color = NavyBg, shape = RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Manual Input",
                    color = BluePrimary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(text = "Meal Name", color = NavyDark, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                        .border(border = BorderStroke(0.5.dp, CreamBorder), shape = RoundedCornerShape(10.dp))
                        .padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (mealName.isEmpty()) {
                        Text(text = "e.g. Chicken Rice Bowl", color = TextMuted, fontSize = 12.sp)
                    }
                    BasicTextField(
                        value = mealName,
                        onValueChange = { mealName = it },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(text = "Category", color = NavyDark, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Breakfast", "Lunch", "Dinner", "Snack").forEach { cat ->
                        val isSelected = selectedCategory == cat
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(36.dp)
                                .background(
                                    color = if (isSelected) NavyBg else Color.White,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .border(
                                    border = BorderStroke(0.5.dp, if (isSelected) NavyBg else CreamBorder),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clickable { selectedCategory = cat },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = cat,
                                color = if (isSelected) BluePrimary else TextSecondary,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(text = "Calories (kcal)", color = NavyDark, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .background(color = Color.White, shape = RoundedCornerShape(10.dp))
                        .border(border = BorderStroke(0.5.dp, CreamBorder), shape = RoundedCornerShape(10.dp))
                        .padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    BasicTextField(
                        value = caloriesText,
                        onValueChange = { caloriesText = it },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(text = "Macros Breakdown (grams)", color = NavyDark, fontSize = 12.sp, fontWeight = FontWeight.Medium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MacroInputField(label = "Protein (g)", value = proteinText, onValueChange = { proteinText = it }, modifier = Modifier.weight(1f))
                    MacroInputField(label = "Carbs (g)", value = carbsText, onValueChange = { carbsText = it }, modifier = Modifier.weight(1f))
                    MacroInputField(label = "Fats (g)", value = fatsText, onValueChange = { fatsText = it }, modifier = Modifier.weight(1f))
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.onSaveManualLog(
                        name = mealName.ifBlank { "Logged Meal" },
                        category = selectedCategory,
                        kcal = caloriesText.toIntOrNull() ?: 500,
                        protein = proteinText.toIntOrNull() ?: 30,
                        carbs = carbsText.toIntOrNull() ?: 50,
                        fats = fatsText.toIntOrNull() ?: 15
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = BluePrimary, contentColor = NavyDark)
            ) {
                Text(text = "Save Meal Log", fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun MacroInputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(text = label, color = TextMuted, fontSize = 9.sp, fontWeight = FontWeight.Normal)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp)
                .background(color = Color.White, shape = RoundedCornerShape(8.dp))
                .border(border = BorderStroke(0.5.dp, CreamBorder), shape = RoundedCornerShape(8.dp))
                .padding(horizontal = 10.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }
    }
}
