package com.example.mytp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.textView)

        lifecycleScope.launch {
            withContext(Dispatchers.IO) {
                try {
                    val response = RetrofitClient.api.getUsers()
                    val users = response.body() ?: emptyList()

                    withContext(Dispatchers.Main) {
                        val text = users.joinToString("\n\n") {
                            "${it.name} - ${it.email}"
                        }
                        textView.text = text
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }
}