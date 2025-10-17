package com.example.eva1

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var editChoclo: EditText
    private lateinit var editCazuela: EditText
    private lateinit var switchPropina: Switch
    private lateinit var tvSubtotalChoclo: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvPropina: TextView
    private lateinit var tvTotal: TextView

    private val precioChoclo = 12000
    private val precioCazuela = 10000

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editChoclo = findViewById(R.id.editTextNumberSigned2)
        editCazuela = findViewById(R.id.editTextNumberSigned3)
        switchPropina = findViewById(R.id.switch1)
        tvSubtotalChoclo = findViewById(R.id.tvSubtotalChoclo)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvSubtotal = findViewById(R.id.textView7)
        tvPropina = findViewById(R.id.textView8)
        tvTotal = findViewById(R.id.textView9)

        editChoclo.addTextChangedListener(textWatcher)
        editCazuela.addTextChangedListener(textWatcher)
        switchPropina.setOnCheckedChangeListener { _, _ -> actualizarTotales() }

        actualizarTotales()
    }

    private val textWatcher = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            actualizarTotales()
        }
        override fun afterTextChanged(s: Editable?) {}
    }

    private fun actualizarTotales() {
        val cantChoclo = editChoclo.text.toString().toIntOrNull() ?: 0
        val cantCazuela = editCazuela.text.toString().toIntOrNull() ?: 0

        val subtotalChoclo = cantChoclo * precioChoclo
        val subtotalCazuela = cantCazuela * precioCazuela
        val subtotalTotal = subtotalChoclo + subtotalCazuela

        // subtotales individuales
        tvSubtotalChoclo.text = " ${formatPeso(subtotalChoclo)}"
        tvSubtotalCazuela.text = " ${formatPeso(subtotalCazuela)}"

        // Propina
        val propina = if (switchPropina.isChecked) (subtotalTotal * 0.1).toInt() else 0

        // Totales generales
        tvSubtotal.text = "Subtotal: ${formatPeso(subtotalTotal)}"
        tvPropina.text = "Propina: ${formatPeso(propina)}"
        tvTotal.text = "Total: ${formatPeso(subtotalTotal + propina)}"
    }

    private fun formatPeso(valor: Int): String {
        val formato = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
        return formato.format(valor)
    }
}
