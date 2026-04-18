package com.example.kitaabghar.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.kitaabghar.models.Book
import com.example.kitaabghar.R
import com.bumptech.glide.Glide

class BookAdapter(
    val books: List<Book>,
    val onClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
//        val tv = view.findViewById<TextView>(R.id.tvBook)
        val image = view.findViewById<ImageView>(R.id.imgBook)
        val title = view.findViewById<TextView>(R.id.tvTitle)
        val author = view.findViewById<TextView>(R.id.tvAuthor)
        val credits = view.findViewById<TextView>(R.id.tvCredits)
        val genre = view.findViewById<TextView>(R.id.tvGenre)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = books.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = books[position]

        holder.title.text = book.title
        holder.author.text = "by ${book.author}"
        holder.credits.text = "Credits: ${book.requiredCredits}"
        holder.genre.text = "Genre: ${book.genre}"

        if (book.imageUrl != null && book.imageUrl.isNotEmpty()) {

            Glide.with(holder.itemView.context)
                .load(book.imageUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(holder.image)

        } else {
            holder.image.setImageResource(book.imageResId)
        }

        holder.itemView.setOnClickListener {
            onClick(book)
        }
    }
}