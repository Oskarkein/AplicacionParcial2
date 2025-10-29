package com.example.aplicacionparcial2.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Product(
    val id: String? = null,
    val name: String,
    val price: Double,
    val description: String
) : Parcelable
