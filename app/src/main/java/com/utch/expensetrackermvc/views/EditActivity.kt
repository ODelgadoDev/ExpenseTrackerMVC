package com.utch.expensetrackermvc.views

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.utch.expensetrackermvc.R
import com.utch.expensetrackermvc.controllers.MainController
import com.utch.expensetrackermvc.models.Expense

class EditActivity : AppCompatActivity() {

    private lateinit var controller: MainController

    private lateinit var etTitle: EditText
    private lateinit var etAmount: EditText
    private lateinit var etDate: EditText
    private lateinit var btnUpdate: Button
    private lateinit var btnCancel: Button

    private var expenseId: Long? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit)

        controller = MainController(this)

        etTitle = findViewById(R.id.etTitle)
        etAmount = findViewById(R.id.etAmount)
        etDate = findViewById(R.id.etDate)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnCancel = findViewById(R.id.btnCancel)

        // recibir ID que mandó MainActivity
        expenseId = intent.getLongExtra("expense_id", -1L).takeIf { it != -1L }

        // cargar datos actuales
        val current = expenseId?.let { controller.getById(it) }
        if (current != null) {
            etTitle.setText(current.title)
            etAmount.setText(current.amount.toString())
            etDate.setText(current.date ?: "")
        }

        btnUpdate.setOnClickListener {
            val id = expenseId
            if (id != null) {
                val updated = Expense(
                    id = id,
                    title = etTitle.text.toString().trim(),
                    amount = etAmount.text.toString().toDoubleOrNull() ?: 0.0,
                    date = etDate.text.toString().trim()
                )
                controller.update(updated)
            }
            finish()
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }
}