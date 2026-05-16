package com.example.mytp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class UserDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_detail)

        val name = intent.getStringExtra("user_name")
        val email = intent.getStringExtra("user_email")

        val textView = findViewById<TextView>(R.id.textViewDetail)
        textView.text = """
            Nom: $name
            Email: $email
        """.trimIndent()
    }
}