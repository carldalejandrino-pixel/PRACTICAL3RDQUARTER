package com.example.myapplication.model

import java.util.UUID

data class Bookmark(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val timeDate: String,
    val location: String,
    val type: String,
    val description: String,
    val isHighlighted: Boolean = false
)