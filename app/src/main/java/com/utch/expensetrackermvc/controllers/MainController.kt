package com.utch.expensetrackermvc.controllers

import android.content.Context
import com.utch.expensetrackermvc.models.Expense
import com.utch.expensetrackermvc.models.ExpenseRepository

class MainController(context: Context) {

    private val repo = ExpenseRepository(context)

    fun getAll(): List<Expense> = repo.getAll()

    fun total(): Double = repo.getTotalAmount()

    fun delete(id: Long) {
        repo.delete(id)
    }

    fun getById(id: Long): Expense? = repo.getById(id)

    fun insert(expense: Expense): Long = repo.insert(expense)

    fun update(expense: Expense): Int = repo.update(expense)
}