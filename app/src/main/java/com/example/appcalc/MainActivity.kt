package com.example.appcalc

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private lateinit var calculadora: Calculadora
    private lateinit var edtNum1: EditText
    private lateinit var edtNum2: EditText
    private lateinit var btnSoma: Button
    private lateinit var btnSub: Button
    private lateinit var btnMult: Button
    private lateinit var btnDiv: Button
    private lateinit var btnLimpar: Button
    private lateinit var txtResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Inicializa a classe Calculadora
        calculadora = Calculadora()

        // Vincula os elementos do layout (XML) às variáveis (Kotlin)
        edtNum1 = findViewById(R.id.edtNum1)
        edtNum2 = findViewById(R.id.edtNum2)
        btnSoma = findViewById(R.id.btnSoma)
        btnSub = findViewById(R.id.btnSub)
        btnMult = findViewById(R.id.btnMult)
        btnDiv = findViewById(R.id.btnDiv)
        txtResultado = findViewById(R.id.txtResultado)
        btnLimpar = findViewById(R.id.btnLimpar)

        // Define a ação para o botão de Soma
        btnSoma.setOnClickListener {
            try {
                val num1 = edtNum1.text.toString().toDouble()
                val num2 = edtNum2.text.toString().toDouble()
                val resultado = calculadora.somar(num1, num2)
                txtResultado.text = "Resultado: $resultado"
            } catch (e: NumberFormatException) {
                txtResultado.text = "Entrada inválida. Digite um número."
            }
        }

        // Define a ação para o botão de Subtração
        btnSub.setOnClickListener {
            try {
                val num1 = edtNum1.text.toString().toDouble()
                val num2 = edtNum2.text.toString().toDouble()
                val resultado = calculadora.subtrair(num1, num2)
                txtResultado.text = "Resultado: $resultado"
            } catch (e: NumberFormatException) {
                txtResultado.text = "Entrada inválida. Digite um número."
            }
        }

        // Define a ação para o botão de Multiplicação
        btnMult.setOnClickListener {
            try {
                val num1 = edtNum1.text.toString().toDouble()
                val num2 = edtNum2.text.toString().toDouble()
                val resultado = calculadora.multiplicar(num1, num2)
                txtResultado.text = "Resultado: $resultado"
            } catch (e: NumberFormatException) {
                txtResultado.text = "Entrada inválida. Digite um número."
            }
        }

        // Define a ação para o botão de Divisão
        btnDiv.setOnClickListener {
            try {
                val num1 = edtNum1.text.toString().toDouble()
                val num2 = edtNum2.text.toString().toDouble()
                val resultado = calculadora.dividir(num1, num2)
                txtResultado.text = "Resultado: $resultado"
            } catch (e: NumberFormatException) {
                txtResultado.text = "Entrada inválida. Digite um número."
            } catch (e: IllegalArgumentException) {
                txtResultado.text = e.message
            }
        }

        // Define a ação para o botão "Limpar"
        btnLimpar.setOnClickListener {
            edtNum1.text.clear()
            edtNum2.text.clear()
            txtResultado.text = ""
        }
    }
}