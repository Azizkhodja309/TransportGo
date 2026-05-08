package com.azizkhodja.transportapp.model

data class Stop(
    val id: Int,
    val name: String,
    val distance: String,
    val lines: List<String>
)
