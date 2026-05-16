package com.arlekin.testpizzamobileapp.domain.model

sealed interface MoneyAmount {
    data class DollarAmount(
        val cents: Long
    ) : MoneyAmount
}
