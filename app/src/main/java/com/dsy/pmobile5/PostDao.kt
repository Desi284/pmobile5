package com.dsy.pmobile5

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface PostDao {

    // Insert satu post
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(post: Post)


    @Update
    suspend fun update(post: Post)


    @Delete
    suspend fun delete(post: Post)


    @Query("SELECT * FROM tabel_post ORDER BY id DESC")
    fun getAllPosts(): LiveData<List<Post>>
}