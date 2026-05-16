package com.example.mytp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val postId     = intent.getIntExtra("post_id", 0)
        val postTitle  = intent.getStringExtra("post_title") ?: ""
        val postBody   = intent.getStringExtra("post_body") ?: ""
        val postUserId = intent.getIntExtra("post_userId", 0)

        findViewById<TextView>(R.id.txtDetailTitle).text  = postTitle
        findViewById<TextView>(R.id.txtDetailBody).text   = postBody
        findViewById<TextView>(R.id.txtDetailUserId).text = "Post #$postId — Auteur userId : $postUserId"

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Détail du Post"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}