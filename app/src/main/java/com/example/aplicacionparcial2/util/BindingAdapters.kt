package com.example.aplicacionparcial2.util

import java.text.NumberFormat
import java.util.Locale

object BindingAdapters {
    @JvmStatic
    fun formatCurrency(value: Double?): String {
        val v = value ?: 0.0
        return NumberFormat.getCurrencyInstance(Locale.getDefault()).format(v)
    }
}
