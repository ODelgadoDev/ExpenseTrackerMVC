package com.utch.expensetrackermvc.models

object Validators {
    fun isNonEmpty(s: String?) = s?.trim()?.isNotEmpty() == true
    fun isPositive(d: Double?) = d != null && d > 0.0
    // Validación simple YYYY-MM-DD
    fun isIsoDate(s: String?): Boolean {
        if (!isNonEmpty(s) || s!!.length != 10) return false
        return s[4] == '-' && s[7] == '-'
    }
}