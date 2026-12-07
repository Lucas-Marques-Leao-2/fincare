package com.example.fincare.ui.transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.fincare.data.repository.TransactionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TransactionExploreViewModel(
    private val transactionRepository: TransactionRepository,
) : ViewModel() {

    private val _uiState: MutableStateFlow<TransactionExploreUiState> =
        MutableStateFlow(TransactionExploreUiState())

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
                val transactions = transactionRepository.findAll()
                _uiState.update { currentState ->
                    currentState.copy(
                        transactions = transactions,
                        isLoading = false,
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
            }
        }
    }
}