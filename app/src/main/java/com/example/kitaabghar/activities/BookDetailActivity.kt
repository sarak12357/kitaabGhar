package com.example.kitaabghar.activities

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.kitaabghar.R

class BookDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_detail)

        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvAuthor = findViewById<TextView>(R.id.tvAuthor)
        val tvGenre = findViewById<TextView>(R.id.tvGenre)
        val tvContent = findViewById<TextView>(R.id.tvContent)
        val imgBook = findViewById<ImageView>(R.id.imgBook)

        val title = intent.getStringExtra("title")
        val author = intent.getStringExtra("author")
        val genre = intent.getStringExtra("genre")
        val image = intent.getIntExtra("image", 0)

        tvTitle.text = title
        tvAuthor.text = "by $author"
        tvGenre.text = "Genre: $genre"

        if (image != 0) {
            imgBook.setImageResource(image)
        }

        //DUMMY CONTENT
        val dummyContent = """
        Once upon a time, in a distant land, there was a young dreamer.
        This dreamer believed in destiny and the power of following one's heart.
        The journey was not easy, filled with obstacles and challenges.
        Yet, each step brought new lessons and growth.
        
        The winds whispered secrets of the universe.
        The stars guided the path in the darkest nights.
        Every encounter had meaning, every struggle had purpose.
        
        The dreamer met strangers who became teachers.
        Some taught courage, others patience.
        Some taught loss, others hope.
        
        Life unfolded like a story written by fate.
        Each chapter revealed something deeper.
        The dreamer realized that the treasure was not just the destination,
        but the journey itself.
        
        Along the way, fears had to be conquered.
        Doubts had to be silenced.
        Faith became the strongest companion.
        
        The journey continued across deserts and mountains.
        Across cities and silent villages.
        Each place added a new perspective.
        
        The dreamer discovered inner strength.
        Learned to listen to the heart.
        Learned that the universe always conspires.
        
        Every ending was a new beginning.
        Every loss carried a hidden gain.
        
        In the end, the dreamer understood:
        Dreams are meant to be pursued.
        Life is meant to be lived fully.
        
        Along the way, fears had to be conquered.
        Doubts had to be silenced.
        Faith became the strongest companion.
        
        The journey continued across deserts and mountains.
        Across cities and silent villages.
        Each place added a new perspective.
        
        The dreamer discovered inner strength.
        Learned to listen to the heart.
        Learned that the universe always conspires.
        
        Every ending was a new beginning.
        Every loss carried a hidden gain.
        
        In the end, the dreamer understood:
        Dreams are meant to be pursued.
        Life is meant to be lived fully.
        
        """.trimIndent()

        tvContent.text = dummyContent
    }
}