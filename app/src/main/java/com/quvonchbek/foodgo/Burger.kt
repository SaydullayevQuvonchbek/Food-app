package com.quvonchbek.foodgo

import java.io.Serializable

data class Burger(
    val id: Int,
    val name: String,
    val brand: String,
    val rating: Double,
    val imageRes: Int,
    val price: Double,
    val description: String,
    val timeMinutes: Int
) : Serializable
