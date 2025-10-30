package com.utch.expensetrackermvc.controllers

import com.utch.expensetrackermvc.models.Validators

object ValidationController {
    fun validateExpenseInput(amount: Double?, category: String?, date: String?): String? {
        if (!Validators.isPositive(amount)) return "El monto debe ser mayor a 0."
        if (!Validators.isNonEmpty(category)) return "La categoría es obligatoria."
        if (!Validators.isIsoDate(date)) return "La fecha debe tener formato YYYY-MM-DD."
        return null
    }
}