package com.example.fincare.ui.accounts

import com.example.fincare.domain.Account

data class AccountsUiState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val errorMsg: String = "",
    val accounts: List<Account> = emptyList(),
)
