package com.utch.expensetrackermvc.views

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar
import com.utch.expensetrackermvc.R
import com.utch.expensetrackermvc.adapters.ExpenseAdapter
import com.utch.expensetrackermvc.controllers.MainController
import com.utch.expensetrackermvc.models.Expense

class MainActivity : AppCompatActivity() {

    private lateinit var controller: MainController
    private lateinit var adapter: ExpenseAdapter

    private lateinit var tvTotalAmount: TextView
    private lateinit var recycler: RecyclerView
    private lateinit var fabAdd: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        controller = MainController(this)

        tvTotalAmount = findViewById(R.id.tvTotal)
        recycler = findViewById(R.id.recycler)
        fabAdd = findViewById(R.id.fabAdd)

        adapter = ExpenseAdapter(
            onItemClick = { expense ->
                // Ir a editar el gasto (puedes cambiarlo a detalle si quieres)
                val i = Intent(this, EditActivity::class.java)
                i.putExtra("expense_id", expense.id)
                startActivity(i)
            },
            onDeleteClick = { expense ->
                deleteExpense(expense)
            }
        )

        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        // swipe-to-delete (deslizar a la derecha)
        val swipeHelper = object : ItemTouchHelper.SimpleCallback(
            0,
            ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val item = adapter.getItemAt(position)
                if (item != null) {
                    deleteExpense(item)
                }
            }
        }
        ItemTouchHelper(swipeHelper).attachToRecyclerView(recycler)

        fabAdd.setOnClickListener {
            startActivity(Intent(this, CreateActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        refresh()
    }

    private fun refresh() {
        val list = controller.getAll()
        adapter.submitList(list)

        val total = controller.total()
        tvTotalAmount.text = String.format("$ %.2f", total)
    }

    private fun deleteExpense(expense: Expense) {
        val id = expense.id
        if (id != null) {
            controller.delete(id)

            Snackbar.make(
                recycler,
                "Gasto \"${expense.title}\" eliminado",
                Snackbar.LENGTH_SHORT
            ).show()

            refresh()
        } else {
            Snackbar.make(
                recycler,
                "Error: no se pudo eliminar",
                Snackbar.LENGTH_SHORT
            ).show()
        }
    }
}