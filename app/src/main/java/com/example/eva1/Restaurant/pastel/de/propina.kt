package com.example.eva1.restaurant.model

import java.text.NumberFormat
import java.util.Locale

class Pedido(
    val choclo: Choclo = Choclo(),
    val cazuela: Cazuela = Cazuela(),
    var incluirPropina: Boolean = false
) {
    private val porcentajePropina = 0.10

    fun subtotal(): Int {
        return choclo.subtotal() + cazuela.subtotal()
    }

    fun propina(): Double {
        return if (incluirPropina) subtotal() * porcentajePropina else 0.0
    }

    fun total(): Double {
        return subtotal() + propina()
    }

    private fun formato(valor: Double): String {
        val format = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
        return format.format(valor)
    }

    fun subtotalFormateado() = formato(subtotal().toDouble())
    fun propinaFormateado() = formato(propina())
    fun totalFormateado() = formato(total())
}
