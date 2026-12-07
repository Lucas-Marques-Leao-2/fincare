package com.example.fincare.ui.home

import com.example.fincare.domain.Investment
import com.example.fincare.domain.Rate
import com.example.fincare.domain.Transaction

data class HomeUiState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val errorMsg: String = "",
    val transactions: List<Transaction> = emptyList(),
    val investments: List<Investment> = emptyList(),
    val rates: List<Rate> = emptyList(),
    val ratesError: Boolean = false,
)
