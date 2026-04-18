package com.example.kitaabghar.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.kitaabghar.R
import com.example.kitaabghar.models.Book

class AdminBookAdapter(
    private val books: List<Book>,
    private val onDelete: (Book) -> Unit,
    private val onEdit: (Book) -> Unit
) : RecyclerView.Adapter<AdminBookAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvTitle)
        val btnDelete: Button = view.findViewById(R.id.btnDelete)
        val btnEdit: Button = view.findViewById(R.id.btnEdit)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_admin_book, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = books.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = books[position]

        holder.title.text = book.title

        holder.btnDelete.setOnClickListener {
            onDelete(book)
        }

        holder.btnEdit.setOnClickListener {
            onEdit(book)
        }
    }
}