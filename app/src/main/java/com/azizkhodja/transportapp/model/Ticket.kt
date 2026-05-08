package com.azizkhodja.transportapp.model

data class Ticket(
    val id: Int,
    val routeName: String,
    val direction: String,
    val date: String,
    val price: Int
)
