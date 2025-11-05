package com.dsy.pmobile5

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import coil.transform.CircleCropTransformation

class PostAdapter(
    private val onOptionClick: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    private var postList: List<Post> = emptyList()

    class PostViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val postAvatar: ImageView = view.findViewById(R.id.iv_post_avatar)
        val postUsername: TextView = view.findViewById(R.id.tv_post_username)
        val postImage: ImageView = view.findViewById(R.id.iv_post_image)
        val postCaption: TextView = view.findViewById(R.id.tv_post_caption)
        val postOptions: ImageButton = view.findViewById(R.id.btn_post_options)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun getItemCount(): Int {
        return postList.size
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]

        holder.postUsername.text = post.username
        holder.postCaption.text = post.caption

        val imageUri = Uri.parse(post.imageUri)
        holder.postImage.load(imageUri) {
            placeholder(R.drawable.image_placeholder)
            error(R.drawable.image_placeholder)
        }

        val context = holder.itemView.context
        val avatarResId = context.resources.getIdentifier(
            post.userAvatar, "drawable", context.packageName
        )

        holder.postAvatar.load(avatarResId) {
            transformations(CircleCropTransformation())
            placeholder(R.drawable.avatar_placeholder)
        }

        holder.postOptions.setOnClickListener {
            onOptionClick(post)
        }
    }

    fun submitList(posts: List<Post>) {
        postList = posts
        notifyDataSetChanged()
    }
}