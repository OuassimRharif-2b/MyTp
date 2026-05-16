package com.example.mytp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Appel API en arrière-plan
        Thread {
            val httpHandler = HttpHandler()
            val jsonStr = httpHandler.makeServiceCall("https://jsonplaceholder.typicode.com/users")

            runOnUiThread {
                if (jsonStr != null) {
                    val users = parseJSON(jsonStr)
                    val adapter = UserAdapter(users) { user ->
                        // Clic sur un utilisateur
                        val intent = Intent(this, UserDetailActivity::class.java)
                        intent.putExtra("user_name", user.name)
                        intent.putExtra("user_email", user.email)
                        intent.putExtra("user_phone", user.phone)
                        intent.putExtra("user_website", user.website)
                        startActivity(intent)
                    }
                    recyclerView.adapter = adapter
                }
            }
        }.start()
    }

    private fun parseJSON(jsonStr: String): List<User> {
        val users = mutableListOf<User>()
        try {
            val jsonArray = JSONArray(jsonStr)
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                val user = User(
                    id = obj.getInt("id"),
                    name = obj.getString("name"),
                    email = obj.getString("email"),
                    phone = obj.getString("phone"),
                    website = obj.getString("website")
                )
                users.add(user)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return users
    }
}