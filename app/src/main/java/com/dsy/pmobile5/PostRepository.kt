package com.dsy.pmobile5

import androidx.lifecycle.LiveData

class PostRepository(private val postDao: PostDao) {


    val allPosts: LiveData<List<Post>> = postDao.getAllPosts()


    suspend fun insert(post: Post) {
        postDao.insert(post)
    }


    suspend fun update(post: Post) {
        postDao.update(post)
    }


    suspend fun delete(post: Post) {
        postDao.delete(post)
    }
}