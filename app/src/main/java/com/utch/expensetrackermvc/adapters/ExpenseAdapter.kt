package com.utch.expensetrackermvc.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.utch.expensetrackermvc.R
import com.utch.expensetrackermvc.models.Expense

class ExpenseAdapter(
    private val onItemClick: (Expense) -> Unit,
    private val onDeleteClick: (Expense) -> Unit
) : RecyclerView.Adapter<ExpenseAdapter.VH>() {

    private val items = mutableListOf<Expense>()

    fun submitList(newItems: List<Expense>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    fun getItemAt(position: Int): Expense? {
        return if (position in items.indices) items[position] else null
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_expense, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val exp = items[position]
        holder.bind(exp)

        holder.itemView.setOnClickListener {
            onItemClick(exp)
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(exp)
        }
    }

    override fun getItemCount(): Int = items.size

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        private val tvAmount: TextView = itemView.findViewById(R.id.tvAmount)
        private val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val btnDelete: LinearLayout = itemView.findViewById(R.id.btnDelete)

        fun bind(e: Expense) {
            tvTitle.text = e.title
            tvAmount.text = String.format("$ %.2f", e.amount)
            tvDate.text = e.date ?: ""
        }
    }
}