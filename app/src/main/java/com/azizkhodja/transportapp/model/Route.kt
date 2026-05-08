package com.azizkhodja.transportapp.model

data class Route(
    val id: Int,
    val type: String,       // "bus", "metro", "taxi", "train"
    val number: String,
    val from: String,
    val to: String,
    val price: Int,
    val time: String,
    val isActive: Boolean
)
