package com.utch.expensetrackermvc.models

data class Expense(
    val id: Long? = null,
    val title: String,
    val amount: Double,
    val date: String? = null
)