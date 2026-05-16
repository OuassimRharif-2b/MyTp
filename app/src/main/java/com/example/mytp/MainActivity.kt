package com.example.mytp

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.example.mytp.adapter.PostAdapter
import com.example.mytp.model.Post
import com.example.mytp.network.RetrofitClient
import okhttp3.OkHttpClient
import okhttp3.Request as OkHttpRequest
import okhttp3.Callback as OkHttpCallback
import okhttp3.Call as OkHttpCall
import okhttp3.Response as OkHttpResponse
import org.json.JSONArray
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.IOException
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var btnLoad: Button
    private lateinit var btnLoadVolley: Button
    private lateinit var btnLoadOkHttp: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnLoad       = findViewById(R.id.btnLoad)
        btnLoadVolley = findViewById(R.id.btnLoadVolley)
        btnLoadOkHttp = findViewById(R.id.btnLoadOkHttp)
        recyclerView  = findViewById(R.id.recyclerView)
        progressBar   = findViewById(R.id.progressBar)

        recyclerView.layoutManager = LinearLayoutManager(this)

        btnLoad.setOnClickListener       { loadPostsWithRetrofit() }
        btnLoadVolley.setOnClickListener { loadPostsWithVolley() }
        btnLoadOkHttp.setOnClickListener { loadPostsWithOkHttp() }
    }

    // ── Volley ──────────────────────────────────────────
    private fun loadPostsWithVolley() {
        showLoading(true)
        val queue = Volley.newRequestQueue(this)
        val request = StringRequest(
            Request.Method.GET,
            "https://jsonplaceholder.typicode.com/posts",
            { response ->
                showLoading(false)
                parseAndDisplay(response)
            },
            { error ->
                showLoading(false)
                Toast.makeText(this, "Erreur Volley : ${error.message}", Toast.LENGTH_LONG).show()
            }
        )
        queue.add(request)
    }

    // ── OkHttp ──────────────────────────────────────────
    private fun loadPostsWithOkHttp() {
        showLoading(true)
        val client = OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .build()

        val request = OkHttpRequest.Builder()
            .url("https://jsonplaceholder.typicode.com/posts")
            .build()

        client.newCall(request).enqueue(object : OkHttpCallback {
            override fun onFailure(call: OkHttpCall, e: IOException) {
                runOnUiThread {
                    showLoading(false)
                    Toast.makeText(
                        this@MainActivity,
                        "Erreur OkHttp : ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

            override fun onResponse(call: OkHttpCall, response: OkHttpResponse) {
                val data = response.body?.string()
                runOnUiThread {
                    showLoading(false)
                    if (data != null) parseAndDisplay(data)
                    else Toast.makeText(
                        this@MainActivity,
                        "Aucune donnée reçue",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        })
    }

    // ── Retrofit ────────────────────────────────────────
    private fun loadPostsWithRetrofit() {
        showLoading(true)
        RetrofitClient.apiService.getPosts().enqueue(object : Callback<List<Post>> {
            override fun onResponse(
                call: Call<List<Post>>,
                response: Response<List<Post>>
            ) {
                showLoading(false)
                if (response.isSuccessful) {
                    val posts = response.body() ?: emptyList()
                    recyclerView.adapter = PostAdapter(posts) { post -> openDetail(post) }
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Erreur HTTP : ${response.code()}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                showLoading(false)
                Toast.makeText(
                    this@MainActivity,
                    "Echec : ${t.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }

    // ── Utilitaires ─────────────────────────────────────
    private fun parseAndDisplay(response: String) {
        val jsonArray = JSONArray(response)
        val posts = mutableListOf<Post>()
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            posts.add(
                Post(
                    userId = obj.getInt("userId"),
                    id     = obj.getInt("id"),
                    title  = obj.getString("title"),
                    body   = obj.getString("body")
                )
            )
        }
        recyclerView.adapter = PostAdapter(posts) { post -> openDetail(post) }
    }

    private fun openDetail(post: Post) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("post_id", post.id)
            putExtra("post_title", post.title)
            putExtra("post_body", post.body)
            putExtra("post_userId", post.userId)
        }
        startActivity(intent)
    }

    private fun showLoading(isLoading: Boolean) {
        progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }
}
