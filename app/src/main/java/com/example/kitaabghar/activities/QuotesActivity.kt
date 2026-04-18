package com.example.kitaabghar.activities

import android.os.Bundle
import android.view.animation.AlphaAnimation
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.kitaabghar.R

class QuotesActivity : AppCompatActivity() {

    private lateinit var tvQuote: TextView
    private lateinit var btnNext: Button

    private val quotes = listOf(
        "Books are a uniquely portable magic. — Stephen King",
        "A reader lives a thousand lives before he dies. — George R.R. Martin",
        "So many books, so little time. — Frank Zappa",
        "Reading is to the mind what exercise is to the body.",
        "A room without books is like a body without a soul.",
        "It is our choices that show what we truly are. — Harry Potter",
        "Not all those who wander are lost. — The Hobbit",
        "Happiness can be found even in the darkest of times.  — Harry Potter",
        "Whatever our souls are made of, his and mine are the same.",
        "You have bewitched me, body and soul.",
        "Real courage is when you know you're licked before you begin.",
        "And, when you want something, all the universe conspires.",
        "Small habits make a big difference.",
        "Once you learn to read, you will be forever free.",
        "Think before you speak. Read before you think.",
        "There is no friend as loyal as a book.",
        "Until I feared I would lose it, I never loved to read.",
        "There is no greater agony than bearing an untold story.",
        "You can never get a cup of tea large enough or a book long enough.",
        "Books open doors to worlds unknown."
    ).shuffled()   //RANDOM ORDER

    private var index = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quotes)

        tvQuote = findViewById(R.id.tvQuote)
        btnNext = findViewById(R.id.btnNext)

        showQuote()

        btnNext.setOnClickListener {
            index = (index + 1) % quotes.size
            animateText()
        }
    }

    private fun showQuote() {
        tvQuote.text = quotes[index]
    }

    private fun animateText() {

        val fadeOut = AlphaAnimation(1f, 0f)
        fadeOut.duration = 200

        val fadeIn = AlphaAnimation(0f, 1f)
        fadeIn.duration = 200

        tvQuote.startAnimation(fadeOut)

        tvQuote.postDelayed({
            showQuote()
            tvQuote.startAnimation(fadeIn)
        }, 200)
    }
}