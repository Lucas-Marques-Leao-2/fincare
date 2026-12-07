package com.example.fincare.ui.transaction

import com.example.fincare.domain.Transaction

data class TransactionExploreUiState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val errorMsg: String = "",
    val transactions: List<Transaction> = emptyList(),
)
