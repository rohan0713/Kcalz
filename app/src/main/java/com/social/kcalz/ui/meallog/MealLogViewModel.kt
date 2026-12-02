package com.social.kcalz.ui.meallog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.social.kcalz.data.repository.KazeChatRepositoryImpl
import com.social.kcalz.domain.model.MealSnapResult
import com.social.kcalz.domain.repository.KazeChatRepository
import com.social.kcalz.domain.usecase.AnalyzeMealSnapUseCase
import com.social.kcalz.domain.usecase.LogManualMealUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MealLogUiState(
    val isAnalyzing: Boolean = false,
    val snapResult: MealSnapResult? = null,
    val isLoggedSuccess: Boolean = false
)

class MealLogViewModel(
    repository: KazeChatRepository = KazeChatRepositoryImpl(),
    private val analyzeMealSnapUseCase: AnalyzeMealSnapUseCase = AnalyzeMealSnapUseCase(repository),
    private val logManualMealUseCase: LogManualMealUseCase = LogManualMealUseCase(repository)
) : ViewModel() {

    private val _uiState = MutableStateFlow(MealLogUiState())
    val uiState: StateFlow<MealLogUiState> = _uiState.asStateFlow()

    fun onSnapPhoto() {
        _uiState.value = MealLogUiState(isAnalyzing = true)
        viewModelScope.launch {
            analyzeMealSnapUseCase().collect { result ->
                _uiState.value = MealLogUiState(
                    isAnalyzing = false,
                    snapResult = result
                )
            }
        }
    }

    fun onConfirmSnapLog() {
        val result = _uiState.value.snapResult ?: return
        logManualMealUseCase(
            name = result.foodName,
            category = result.category,
            kcal = result.estimatedKcal,
            protein = result.protein,
            carbs = result.carbs,
            fats = result.fats
        )
        _uiState.value = _uiState.value.copy(isLoggedSuccess = true)
    }

    fun onSaveManualLog(
        name: String,
        category: String,
        kcal: Int,
        protein: Int,
        carbs: Int,
        fats: Int
    ) {
        logManualMealUseCase(name, category, kcal, protein, carbs, fats)
        _uiState.value = MealLogUiState(isLoggedSuccess = true)
    }
}
