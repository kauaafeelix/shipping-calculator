package com.weg.shipping_calculator

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editRegiao = findViewById<EditText>(R.id.editRegiao)
        val editValor = findViewById<EditText>(R.id.editValor)
        val textPercentual = findViewById<TextView>(R.id.textPercentual)
        val textFrete = findViewById<TextView>(R.id.textFrete)
        val textTotal = findViewById<TextView>(R.id.textTotal)
        val layoutResultado = findViewById<LinearLayout>(R.id.layoutResultado)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)

        btnCalcular.setOnClickListener {

            // 1. Captura os dados
            val regiao = editRegiao.text.toString().trim()
            val valor = editValor.text.toString().toFloatOrNull()

            // 2. Valida o valor
            if (valor == null) {
                textPercentual.text = "Valor inválido"
                textFrete.text = "—"
                textTotal.text = "—"
                return@setOnClickListener
            }

            // 3. Determina o percentual pelo when
            val percentual: Float? = when (regiao.uppercase()) {
                "SUL"          -> 0.05f
                "SUDESTE"      -> 0.07f
                "CENTRO-OESTE" -> 0.08f
                "NORDESTE"     -> 0.10f
                "NORTE"        -> 0.12f
                else           -> null
            }

            // 4. Valida a região
            if (percentual == null) {
                textPercentual.text = "Região inválida"
                textFrete.text = "—"
                textTotal.text = "—"
                layoutResultado.setBackgroundColor(Color.GRAY)
                return@setOnClickListener
            }

            // 5. Calcula
            val valorFrete = valor * percentual
            val valorTotal = valor + valorFrete

            // 6. Exibe os resultados
            textPercentual.text = "${(percentual * 100).toInt()}%"
            textFrete.text = "R$ %.2f".format(valorFrete)
            textTotal.text = "R$ %.2f".format(valorTotal)

            // 7. Cor por faixa de frete
            if (percentual <= 0.07f) {
                layoutResultado.setBackgroundColor(Color.parseColor("#00BB00"))
            } else {
                layoutResultado.setBackgroundColor(Color.parseColor("#CC0000"))
            }
        }
    }
}