package com.example.kitaabghar

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.kitaabghar.activities.*
import com.example.kitaabghar.adapters.BookAdapter
import com.example.kitaabghar.database.AppDatabase
import com.example.kitaabghar.models.Book
import com.example.kitaabghar.models.User
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.navigation.NavigationView

class MainActivity : AppCompatActivity() {

    lateinit var db: AppDatabase
    var userId: Int = -1
    var user: User? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = AppDatabase.getDB(this)

        //Get user
        userId = intent.getIntExtra("userId", -1)
        val tempUser = db.userDao().getUserById(userId)

        if (tempUser == null) {
            Toast.makeText(this, "User error", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        user = tempUser

        //Views
        val tvCredits = findViewById<TextView>(R.id.tvCredits)
        val btnDrawer = findViewById<ImageView>(R.id.btnDrawer)
        val drawer = findViewById<DrawerLayout>(R.id.drawerLayout)
        val navView = findViewById<NavigationView>(R.id.navigationView)
        val fabQuiz = findViewById<FloatingActionButton>(R.id.fabQuiz)

        val recyclerTrending = findViewById<RecyclerView>(R.id.recyclerTrending)
        val recyclerClassics = findViewById<RecyclerView>(R.id.recyclerClassics)
        val recyclerFantasy = findViewById<RecyclerView>(R.id.recyclerFantasy)
        val recyclerSelfHelp = findViewById<RecyclerView>(R.id.recyclerSelfHelp)

        //Credits
        tvCredits.text = "Credits: ${user!!.credits}"

        //Insert books
        insertBooks()

        // GET BOOKS (IMPORTANT - BEFORE FILTER)
        val books = db.bookDao().getAllBooks()

        //FILTER BY GENRE
        val trending = books.filter { it.genre == "Fiction" }
        val classics = books.filter { it.genre == "Classic" }
        val fantasy = books.filter { it.genre == "Fantasy" }
        val selfHelp = books.filter { it.genre == "Self Growth" }

        //SETUP RECYCLERS
        setupRecycler(recyclerTrending, trending)
        setupRecycler(recyclerClassics, classics)
        setupRecycler(recyclerFantasy, fantasy)
        setupRecycler(recyclerSelfHelp, selfHelp)

        //Drawer
        btnDrawer.setOnClickListener {
            drawer.openDrawer(GravityCompat.START)
        }

        navView.setNavigationItemSelectedListener {

            when (it.itemId) {
                R.id.menuQuotes -> startActivity(Intent(this, QuotesActivity::class.java))
                R.id.menuQuiz -> startActivity(Intent(this, QuizActivity::class.java))
                R.id.menuAbout -> startActivity(Intent(this, AboutActivity::class.java))
                R.id.menuLogout -> {
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                }
            }

            drawer.closeDrawer(GravityCompat.START)
            true
        }

        //Quiz
        fabQuiz.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("userId", userId)
            startActivity(intent)
        }
    }

    //Recycler setup
    private fun setupRecycler(recycler: RecyclerView, list: List<Book>) {

        recycler.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        recycler.adapter = BookAdapter(list) { book ->

            if (user!!.credits >= book.requiredCredits) {

                user!!.credits -= book.requiredCredits
                db.userDao().update(user!!)

                val intent = Intent(this, BookDetailActivity::class.java)
                intent.putExtra("title", book.title)
                intent.putExtra("author", book.author)
                intent.putExtra("content", book.content)
                intent.putExtra("image", book.imageResId)
                intent.putExtra("genre", book.genre)

                startActivity(intent)

            } else {
                Toast.makeText(this, "Not enough credits!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun insertBooks() {
        if (db.bookDao().getAllBooks().isEmpty()) {

            //FICTION (TRENDING)
            db.bookDao().insert(
                Book(
                    title = "The Alchemist",
                    author = "Paulo Coelho",
                    content = "A story about dreams...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book1,
                    imageUrl = null,
                    requiredCredits = 10,
                    genre = "Fiction"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "The Great Gatsby",
                    author = "F. Scott Fitzgerald",
                    content = "Classic story...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book2,
                    imageUrl = null,
                    requiredCredits = 12,
                    genre = "Fiction"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "1984",
                    author = "George Orwell",
                    content = "Dystopian world...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book3,
                    imageUrl = null,
                    requiredCredits = 15,
                    genre = "Fiction"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "To Kill a Mockingbird",
                    author = "Harper Lee",
                    content = "Justice story...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book4,
                    imageUrl = null,
                    requiredCredits = 14,
                    genre = "Fiction"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "Wuthering Heights",
                    author = "Emily Bronte",
                    content = "Love story...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book1,
                    imageUrl = null,
                    requiredCredits = 11,
                    genre = "Fiction"
                )
            )

            // 📚 CLASSICS
            db.bookDao().insert(
                Book(
                    title = "Pride and Prejudice",
                    author = "Jane Austen",
                    content = "Romantic novel...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book2,
                    imageUrl = null,
                    requiredCredits = 10,
                    genre = "Classic"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "Jane Eyre",
                    author = "Charlotte Bronte",
                    content = "Coming of age...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book3,
                    imageUrl = null,
                    requiredCredits = 12,
                    genre = "Classic"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "Moby Dick",
                    author = "Herman Melville",
                    content = "Whale hunt...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book4,
                    imageUrl = null,
                    requiredCredits = 15,
                    genre = "Classic"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "War and Peace",
                    author = "Leo Tolstoy",
                    content = "Historical epic...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book1,
                    imageUrl = null,
                    requiredCredits = 20,
                    genre = "Classic"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "Great Expectations",
                    author = "Charles Dickens",
                    content = "Life journey...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book2,
                    imageUrl = null,
                    requiredCredits = 13,
                    genre = "Classic"
                )
            )

            // 🧙 FANTASY
            db.bookDao().insert(
                Book(
                    title = "Harry Potter",
                    author = "J.K. Rowling",
                    content = "Magic world...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book3,
                    imageUrl = null,
                    requiredCredits = 20,
                    genre = "Fantasy"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "The Hobbit",
                    author = "J.R.R. Tolkien",
                    content = "Adventure...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book4,
                    imageUrl = null,
                    requiredCredits = 12,
                    genre = "Fantasy"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "Game of Thrones",
                    author = "George R.R. Martin",
                    content = "Power struggle...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book1,
                    imageUrl = null,
                    requiredCredits = 18,
                    genre = "Fantasy"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "The Witcher",
                    author = "Andrzej Sapkowski",
                    content = "Monster hunter...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book2,
                    imageUrl = null,
                    requiredCredits = 16,
                    genre = "Fantasy"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "Percy Jackson",
                    author = "Rick Riordan",
                    content = "Greek mythology...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book3,
                    imageUrl = null,
                    requiredCredits = 14,
                    genre = "Fantasy"
                )
            )

            // 💡 SELF HELP
            db.bookDao().insert(
                Book(
                    title = "Atomic Habits",
                    author = "James Clear",
                    content = "Build habits...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book4,
                    imageUrl = null,
                    requiredCredits = 15,
                    genre = "Self Growth"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "The Power of Now",
                    author = "Eckhart Tolle",
                    content = "Mindfulness...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book1,
                    imageUrl = null,
                    requiredCredits = 12,
                    genre = "Self Growth"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "Think and Grow Rich",
                    author = "Napoleon Hill",
                    content = "Success mindset...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book2,
                    imageUrl = null,
                    requiredCredits = 14,
                    genre = "Self Growth"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "Make Your Bed",
                    author = "Admiral McRaven",
                    content = "Discipline...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book3,
                    imageUrl = null,
                    requiredCredits = 10,
                    genre = "Self Growth"
                )
            )

            db.bookDao().insert(
                Book(
                    title = "Grit",
                    author = "Angela Duckworth",
                    content = "Perseverance...\n\nLine 1\nLine 2\nLine 3",
                    imageResId = R.drawable.book4,
                    imageUrl = null,
                    requiredCredits = 13,
                    genre = "Self Growth"
                )
            )
        }
    }

    override fun onResume() {
        super.onResume()

        val updatedUser = db.userDao().getUserById(userId)
        if (updatedUser != null) {
            user = updatedUser
            val tvCredits = findViewById<TextView>(R.id.tvCredits)
            tvCredits.text = "Credits: ${user!!.credits}"
        }
    }
}