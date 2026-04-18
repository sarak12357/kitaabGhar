package com.example.kitaabghar.activities

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kitaabghar.R
import com.example.kitaabghar.adapters.AdminBookAdapter
import com.example.kitaabghar.database.AppDatabase
import com.example.kitaabghar.models.Book

class AdminActivity : AppCompatActivity() {

    lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_admin)

        db = AppDatabase.getDB(this)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etAuthor = findViewById<EditText>(R.id.etAuthor)
        val etGenre = findViewById<EditText>(R.id.etGenre)
        val etContent = findViewById<EditText>(R.id.etContent)
        val etCredits = findViewById<EditText>(R.id.etCredits)
        val btnAdd = findViewById<Button>(R.id.btnAddBook)
        val btnLogout = findViewById<TextView>(R.id.btnLogout)

        val recycler = findViewById<RecyclerView>(R.id.recyclerAdminBooks)
        recycler.layoutManager = LinearLayoutManager(this)

        fun loadBooks() {
            val books = db.bookDao().getAllBooks()

            recycler.adapter = AdminBookAdapter(
                books,
                onDelete = { book ->
                    db.bookDao().delete(book)
                    Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show()
                    loadBooks()
                },
                onEdit = { book ->
                    etTitle.setText(book.title)
                    etAuthor.setText(book.author)
                    etGenre.setText(book.genre)
                    etContent.setText(book.content)
                    etCredits.setText(book.requiredCredits.toString())

                    db.bookDao().delete(book) // simple edit = delete + re-add
                }
            )
        }

        loadBooks()

        //ADD BOOK
        btnAdd.setOnClickListener {

            val title = etTitle.text.toString()
            val author = etAuthor.text.toString()
            val genre = etGenre.text.toString()
            val content = etContent.text.toString()
            val credits = etCredits.text.toString().toIntOrNull()

            if (title.isEmpty() || author.isEmpty() || genre.isEmpty() || content.isEmpty() || credits == null) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            db.bookDao().insert(
                Book(
                    title = title,
                    author = author,
                    content = content,
                    imageResId = android.R.drawable.ic_menu_gallery,
                    requiredCredits = credits,
                    genre = genre
                )
            )

            Toast.makeText(this, "Book Added!", Toast.LENGTH_SHORT).show()

            etTitle.text.clear()
            etAuthor.text.clear()
            etGenre.text.clear()
            etContent.text.clear()
            etCredits.text.clear()
        }

        //LOGOUT
        btnLogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}