package com.example.eva1.restaurant.model

import java.text.NumberFormat
import java.util.Locale

class Choclo(
    var cantidad: Int = 0
) {
    private val precioUnitario = 12000

    fun subtotal(): Int {
        return cantidad * precioUnitario
    }

    fun subtotalFormateado(): String {
        val format = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
        return format.format(subtotal())
    }
}
