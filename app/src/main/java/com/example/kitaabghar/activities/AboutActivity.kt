package com.example.kitaabghar.activities

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.kitaabghar.R

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)
        val view = findViewById<View>(android.R.id.content)
        view.alpha = 0f
        view.animate().alpha(1f).setDuration(600).start()
    }
}