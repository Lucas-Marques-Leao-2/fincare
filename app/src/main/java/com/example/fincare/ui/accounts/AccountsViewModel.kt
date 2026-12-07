package com.example.fincare.ui.accounts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fincare.data.repository.AccountRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AccountsViewModel(
    private val accountRepository: AccountRepository,
) : ViewModel() {

    private val _uiState: MutableStateFlow<AccountsUiState> = MutableStateFlow(AccountsUiState())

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
                val accounts = accountRepository.findAll()
                _uiState.update { currentState ->
                    currentState.copy(
                        accounts = accounts,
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
