package com.example.fincare.ui.explore

import com.example.fincare.domain.Accommodation

data class ExploreUiState(
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val errorMsg: String = "",
    val accommodations: List<Accommodation> = emptyList()
)