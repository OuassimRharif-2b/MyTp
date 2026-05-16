package com.example.mytp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.textView)
        val queue = Volley.newRequestQueue(this)
        val url = "https://jsonplaceholder.typicode.com/users"

        val jsonArrayRequest = JsonArrayRequest(
            Request.Method.GET, url, null,
            { response ->
                try {
                    val users = mutableListOf<User>()
                    for (i in 0 until response.length()) {
                        val obj = response.getJSONObject(i)
                        val user = User(
                            id = obj.getInt("id"),
                            name = obj.getString("name"),
                            email = obj.getString("email")
                        )
                        users.add(user)
                    }

                    val text = users.joinToString("\n\n") {
                        "${it.name} - ${it.email}"
                    }
                    textView.text = text
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            },
            { error ->
                textView.text = "Erreur: ${error.message}"
                error.printStackTrace()
            }
        )

        queue.add(jsonArrayRequest)
    }
}