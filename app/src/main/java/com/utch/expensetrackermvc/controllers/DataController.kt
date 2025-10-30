package com.utch.expensetrackermvccontrollers

import android.content.Context

import com.utch.expensetrackermvc.models.ExpenseRepository
import com.utch.expensetrackermvc.models.Expense

class DataController(context: Context) {

    private val repo = ExpenseRepository(context)

    fun create(expense: Expense): Long = repo.insert(expense)

    fun findAll(): List<Expense> = repo.getAll()

    fun findById(id: Long): Expense? = repo.getById(id)

    // Si tu repositorio ya tiene getTotalAmount(), puedes llamar a repo.getTotalAmount()
    fun totalAmount(): Double = repo.getAll().sumOf { it.amount }

    fun update(expense: Expense): Int = repo.update(expense)

    fun delete(id: Long): Int = repo.delete(id)
}