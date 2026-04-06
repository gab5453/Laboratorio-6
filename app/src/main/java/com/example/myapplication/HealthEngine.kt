package com.example.myapplication

fun clasificarIMC(peso: Double, altura: Double): String {
    // Calculo del peso
    val imc = peso / (altura * altura)
    var res: String
    // Estructura when que clasifica el caso y nos devuelve un String de resultado
    when {
        imc < 18.5 -> res = "Bajo peso"
        imc < 25.0 -> res = "Peso normal"
        imc < 30.0 -> res = "Sobrepeso"
        else -> res = "Obesidad"
    }
    return res
}
