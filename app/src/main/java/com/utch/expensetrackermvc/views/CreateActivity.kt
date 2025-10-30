package com.utch.expensetrackermvc.views

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.utch.expensetrackermvc.R
import com.utch.expensetrackermvc.controllers.MainController
import com.utch.expensetrackermvc.models.Expense

class CreateActivity : AppCompatActivity() {

    private lateinit var controller: MainController

    private lateinit var etTitle: EditText
    private lateinit var etAmount: EditText
    private lateinit var etDate: EditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create)

        controller = MainController(this)

        etTitle = findViewById(R.id.etTitle)
        etAmount = findViewById(R.id.etAmount)
        etDate = findViewById(R.id.etDate)
        btnSave = findViewById(R.id.btnSave)
        btnCancel = findViewById(R.id.btnCancel)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val amount = etAmount.text.toString().toDoubleOrNull() ?: 0.0
            val date = etDate.text.toString().trim()

            val newExpense = Expense(
                title = title,
                amount = amount,
                date = date
            )

            controller.insert(newExpense)
            finish()
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }
}