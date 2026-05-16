package com.example.mytp

import android.view.LayoutInflater
import android.view.TextView
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class UserAdapter(
    private val users: List<User>,
    private val onUserClick: (User) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return UserViewHolder(view)
    }

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.bind(user, onUserClick)
    }

    override fun getItemCount() = users.size

    class UserViewHolder(itemView: android.view.View) : RecyclerView.ViewHolder(itemView) {
        fun bind(user: User, onUserClick: (User) -> Unit) {
            val text1 = itemView.findViewById<TextView>(android.R.id.text1)
            val text2 = itemView.findViewById<TextView>(android.R.id.text2)

            text1.text = user.name
            text2.text = user.email

            itemView.setOnClickListener {
                onUserClick(user)
            }
        }
    }
}