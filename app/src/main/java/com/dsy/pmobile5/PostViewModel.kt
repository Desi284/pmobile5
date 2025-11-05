package com.dsy.pmobile5

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class PostViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: PostRepository
    val allPosts: LiveData<List<Post>>

    init {
        // Inisialisasi database, dao, dan repository
        val postDao = AppDatabase.getDatabase(application).postDao()
        repository = PostRepository(postDao)
        allPosts = repository.allPosts
    }

    // Fungsi insert (dijalankan di background thread via viewModelScope)
    fun insert(post: Post) = viewModelScope.launch {
        repository.insert(post)
    }

    // Fungsi update
    fun update(post: Post) = viewModelScope.launch {
        repository.update(post)
    }

    // Fungsi delete
    fun delete(post: Post) = viewModelScope.launch {
        repository.delete(post)
    }
}