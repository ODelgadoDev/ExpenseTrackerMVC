package com.utch.expensetrackermvc.models

import android.content.ContentValues
import android.content.Context

class ExpenseRepository(context: Context) {

    private val dbHelper = DatabaseHelper(context)

    fun getAll(): List<Expense> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            "expenses",
            null,
            null,
            null,
            null,
            null,
            "id DESC"
        )

        val list = mutableListOf<Expense>()
        cursor.use {
            val idxId = it.getColumnIndexOrThrow("id")
            val idxTitle = it.getColumnIndexOrThrow("title")
            val idxAmount = it.getColumnIndexOrThrow("amount")
            val idxDate = it.getColumnIndexOrThrow("date")
            while (it.moveToNext()) {
                list.add(
                    Expense(
                        id = it.getLong(idxId),
                        title = it.getString(idxTitle),
                        amount = it.getDouble(idxAmount),
                        date = it.getString(idxDate)
                    )
                )
            }
        }
        return list
    }

    fun getTotalAmount(): Double {
        val db = dbHelper.readableDatabase
        db.rawQuery("SELECT SUM(amount) FROM expenses", null).use { c ->
            return if (c.moveToFirst()) c.getDouble(0) else 0.0
        }
    }

    fun insert(expense: Expense): Long {
        val db = dbHelper.writableDatabase
        val cv = ContentValues().apply {
            put("title", expense.title)
            put("amount", expense.amount)
            put("date", expense.date)
        }
        return db.insert("expenses", null, cv)
    }

    fun getById(id: Long): Expense? {
        val db = dbHelper.readableDatabase
        db.query(
            "expenses",
            null,
            "id=?",
            arrayOf(id.toString()),
            null,
            null,
            null
        ).use { c ->
            return if (c.moveToFirst()) {
                Expense(
                    id = c.getLong(c.getColumnIndexOrThrow("id")),
                    title = c.getString(c.getColumnIndexOrThrow("title")),
                    amount = c.getDouble(c.getColumnIndexOrThrow("amount")),
                    date = c.getString(c.getColumnIndexOrThrow("date"))
                )
            } else {
                null
            }
        }
    }

    fun update(expense: Expense): Int {
        val id = expense.id ?: return 0
        val db = dbHelper.writableDatabase
        val cv = ContentValues().apply {
            put("title", expense.title)
            put("amount", expense.amount)
            put("date", expense.date)
        }
        return db.update("expenses", cv, "id=?", arrayOf(id.toString()))
    }

    fun delete(id: Long): Int {
        val db = dbHelper.writableDatabase
        return db.delete("expenses", "id=?", arrayOf(id.toString()))
    }
}