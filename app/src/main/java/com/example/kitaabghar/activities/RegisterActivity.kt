package com.example.kitaabghar.activities

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kitaabghar.R
import com.example.kitaabghar.database.AppDatabase
import com.example.kitaabghar.models.User

class RegisterActivity : AppCompatActivity() {

    lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        db = AppDatabase.getDB(this)

        val username = findViewById<EditText>(R.id.etUsername)
        val password = findViewById<EditText>(R.id.etPassword)
        val registerBtn = findViewById<Button>(R.id.btnRegister)

        registerBtn.setOnClickListener {

            val user = User(
                username = username.text.toString(),
                password = password.text.toString(),
                credits = 0
            )

            db.userDao().insert(user)

            Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show()

            finish() // go back to login
        }
    }
}