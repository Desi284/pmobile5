package com.dsy.pmobile5

import android.os.Parcelable //
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize //

@Parcelize //
@Entity(tableName = "tabel_post")
data class Post(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val username: String,
    val caption: String,

    val imageUri: String,
    val userAvatar: String
) : Parcelable // <-- TAMBAH : Parcelable INI