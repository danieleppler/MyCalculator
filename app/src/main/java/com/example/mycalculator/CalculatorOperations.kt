package com.example.mycalculator

enum class CalculatorOperations(val symbol: String) {
    ADD("+"),
    SUBTRACT("-"),
    MULTIPLY("×"),
    DIVIDE("÷"),
    PERCENTAGE("%");

    companion object {
        fun fromSymbol(symbol: String): CalculatorOperations? {
            return entries.find { it.symbol == symbol }
        }
    }
}