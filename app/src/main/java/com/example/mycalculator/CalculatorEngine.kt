package com.example.mycalculator


fun appendOperatorToEquationEngine(currentEquation :String, charToAdd : Char) : String{
    if(currentEquation.isEmpty()) return currentEquation + charToAdd
    return if(CalculatorOperations.fromSymbol(currentEquation.last().toString()) != null)
        currentEquation.dropLast(1) + charToAdd
    else currentEquation + charToAdd
}

fun appendNumberToEquationEngine(currentEquation :String, numberToAdd : Char) : String{
    return currentEquation + numberToAdd
}

fun appendParenthesesToEquationEngine(currentEquation: String) : String{
    if(currentEquation.isNotEmpty() && (currentEquation.last().isDigit() || currentEquation.last() ==')')
        && currentEquation.count{it == '('} != currentEquation.count{it == ')'})
        return "$currentEquation)"
    return "$currentEquation("
}

fun clearEquationEngine() : String{
    return ""
}

fun deleteLastCharFromEquationEngine(currentEquation: String) : String{
    if(currentEquation.isEmpty()) return ""
    return currentEquation.dropLast(1)
}

fun appendDecimalToEquationEngine(currentEquation: String) : String {
    if(currentEquation.isEmpty()) return "$currentEquation."
    return if(currentEquation.last() != '.')
        "$currentEquation."
    else currentEquation
}

fun calculateEquationEngine(equation: String) : String{
    if (equation.isBlank()) return "0.0"

    // Clean the input - remove spaces and replace display symbols with standard ones
    val cleanEquation = equation.replace(" ", "")
        .replace("×", "*")
        .replace("÷", "/")

    // Validate the equation format
    if (!isValidEquation(cleanEquation)) {
        return "Invalid equation format"
    }

    return evaluateExpression(cleanEquation)
}

fun isValidEquation(equation: String): Boolean {
    // Check for balanced parentheses
    var parenthesesCount = 0
    for (char in equation) {
        when (char) {
            '(' -> parenthesesCount++
            ')' -> parenthesesCount--
        }
        if (parenthesesCount < 0) return false
    }
    if (parenthesesCount != 0) return false

    // Check that equation doesn't start/end with operators (except negative)
    if (equation.isEmpty()) return false
    if (equation.last() in "+-*/") return false

    return true
}

private fun evaluateExpression(expression: String): String {
    // Handle negative numbers at start
    val expr = if (expression.startsWith("-")) "0$expression" else expression

    // Parse numbers and operators
    val numbers = mutableListOf<Double>()
    val operators = mutableListOf<Char>()

    var i = 0
    while (i < expr.length) {
        when {
            expr[i].isDigit() || expr[i] == '.' -> {
                // Parse number
                val numStart = i
                while (i < expr.length && (expr[i].isDigit() || expr[i] == '.')) {
                    i++
                }
                numbers.add(expr.substring(numStart, i).toDouble())
            }
            expr[i] in "+-*/" -> {
                operators.add(expr[i])
                i++
            }
            expr[i] == '(' -> {
                // Find matching closing parenthesis
                var depth = 1
                val start = i + 1
                i++
                while (i < expr.length && depth > 0) {
                    if (expr[i] == '(') depth++
                    else if (expr[i] == ')') depth--
                    i++
                }
                // Recursively evaluate the expression inside parentheses
                numbers.add(evaluateExpression(expr.substring(start, i - 1)).toDouble())
            }
            else -> i++
        }
    }

    // Handle multiplication and division first (higher precedence)
    var numIndex = 0
    while (numIndex < operators.size) {
        if (operators[numIndex] == '*' || operators[numIndex] == '/') {
            val result = when (operators[numIndex]) {
                '*' -> numbers[numIndex] * numbers[numIndex + 1]
                '/' -> {
                    if (numbers[numIndex + 1] == 0.0) {
                        throw ArithmeticException("Division by zero")
                    }
                    numbers[numIndex] / numbers[numIndex + 1]
                }
                else -> 0.0
            }
            numbers[numIndex] = result
            numbers.removeAt(numIndex + 1)
            operators.removeAt(numIndex)
        } else {
            numIndex++
        }
    }

    // Handle addition and subtraction (lower precedence)
    numIndex = 0
    while (numIndex < operators.size) {
        val result = when (operators[numIndex]) {
            '+' -> numbers[numIndex] + numbers[numIndex + 1]
            '-' -> numbers[numIndex] - numbers[numIndex + 1]
            else -> 0.0
        }
        numbers[numIndex] = result
        numbers.removeAt(numIndex + 1)
        operators.removeAt(numIndex)
    }

    return numbers.firstOrNull()?.formatResult() ?: "0.0"
}

// Helper extension for formatting results
fun Double.formatResult(): String {
    val formatted = String.format("%.10f", this).trimEnd('0').trimEnd('.')
    return formatted
}