package com.juliaduran.calculadoraav2.domain

object Calculations {
 fun parse(text: String): Double? = text.trim().replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() && it > 0 }
 fun bmi(weight: Double, heightCm: Double): Double {
  require(weight.isFinite() && heightCm.isFinite() && weight > 0 && heightCm > 0)
  return (weight / (heightCm / 100) / (heightCm / 100)).also { require(it.isFinite() && it > 0) }
 }
 fun category(value: Double): String = when {
  value < 18.5 -> "Abaixo do peso"
  value < 25 -> "Faixa adequada"
  value < 30 -> "Sobrepeso"
  value < 35 -> "Obesidade grau I"
  value < 40 -> "Obesidade grau II"
  else -> "Obesidade grau III"
 }
}
