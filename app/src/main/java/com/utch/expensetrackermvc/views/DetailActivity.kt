package com.utch.expensetrackermvc.views

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.utch.expensetrackermvc.R
import com.utch.expensetrackermvc.controllers.MainController

class DetailActivity : AppCompatActivity() {

    private lateinit var controller: MainController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        controller = MainController(this)

        val tvTitle: TextView = findViewById(R.id.tvTitle)
        val tvAmount: TextView = findViewById(R.id.tvAmount)
        val tvDate: TextView? = findViewById(R.id.tvDate)

        val id = intent.getLongExtra("expense_id", -1L)
        val exp = controller.getById(id) ?: return finish()

        tvTitle.text = exp.title
        tvAmount.text = String.format("$ %.2f", exp.amount)
        tvDate?.text = exp.date ?: ""
    }
}