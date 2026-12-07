package com.example.fincare.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fincare.data.repository.HomeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val homeRepository: HomeRepository,
) : ViewModel() {

    private val _uiState: MutableStateFlow<HomeUiState> = MutableStateFlow(HomeUiState())

    val uiState get() = _uiState.asStateFlow()

    init {
        fetchData()
    }

    fun fetchData() {
        viewModelScope.launch {
            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = true
                )
            }

            try {
                val transactions = homeRepository.findTransactions()
                val investments = homeRepository.findInvestments()
                _uiState.update { currentState ->
                    currentState.copy(
                        transactions = transactions,
                        investments = investments,
                        isError = false,
                        errorMsg = "",
                    )
                }
            } catch (e: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        isLoading = false,
                        isError = true,
                        errorMsg = "Aconteceu um erro!",
                    )
                }
                return@launch
            }

            try {
                val rates = homeRepository.findRates()
                _uiState.update { currentState ->
                    currentState.copy(
                        rates = rates,
                        ratesError = false,
                        isLoading = false,
                    )
                }
            } catch (e: Exception) {
                _uiState.update { currentState ->
                    currentState.copy(
                        rates = emptyList(),
                        ratesError = true,
                        isLoading = false,
                    )
                }
            }
        }
    }
}
