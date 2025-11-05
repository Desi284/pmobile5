package com.dsy.pmobile5

// Ini data class sederhana, BUKAN entity database
data class Story(
    val username: String,

    // Kita akan simpan ID gambar dari drawable (misal: R.drawable.avatar1)
    val userAvatar: Int
)