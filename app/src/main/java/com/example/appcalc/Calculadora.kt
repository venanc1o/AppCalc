package com.example.appcalc

class Calculadora {
    fun somar(num1: Double, num2: Double): Double {
        return num1 + num2
    }

    fun subtrair(num1: Double, num2: Double): Double {
        return num1 - num2
    }

    fun multiplicar(num1: Double, num2: Double): Double {
        return num1 * num2
    }

    fun dividir(num1: Double, num2: Double): Double {
        if (num2 == 0.0) {
            throw IllegalArgumentException("Divisão por zero não é permitida.")
        }
        return num1 / num2
    }
}