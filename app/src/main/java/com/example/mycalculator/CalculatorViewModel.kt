package com.example.mycalculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow


class CalculatorViewModel : ViewModel() {
    private var _currentEquation  =  MutableStateFlow("")
    val currentEquation : StateFlow<String> = _currentEquation.asStateFlow()
    private var isCalculationJustMade : Boolean = false

    fun appendNumberToEquation(numberToAdd: Char){
        if(isCalculationJustMade)
        {
            clearEquation()
            isCalculationJustMade = false
        }
        _currentEquation.value = appendNumberToEquationEngine(currentEquation.value,numberToAdd)
    }

    fun appendOperatorToEquation(operatorToAdd:Char){
        isCalculationJustMade = false
        _currentEquation.value = appendOperatorToEquationEngine(currentEquation.value,operatorToAdd)
    }

    fun appendParenthesesToEquation(){
        if(isCalculationJustMade)
        {
            clearEquation()
            isCalculationJustMade = false
        }
        _currentEquation.value = appendParenthesesToEquationEngine(currentEquation.value)
    }

    fun clearEquation(){
        _currentEquation.value = clearEquationEngine()
    }

    fun deleteLastCharFromEquation(){
        if(isCalculationJustMade)
        {
            clearEquation()
            isCalculationJustMade = false
        }
        _currentEquation.value = deleteLastCharFromEquationEngine(currentEquation.value)
    }

    fun appendDecimalToEquation(){
        if(isCalculationJustMade)
        {
            clearEquation()
            isCalculationJustMade = false
        }
        _currentEquation.value = appendDecimalToEquationEngine(currentEquation.value)
    }

    fun calculateEquation(){
        isCalculationJustMade = true
        _currentEquation.value =  calculateEquationEngine(currentEquation.value)
    }

    fun appendSubtractToEquation(){
        isCalculationJustMade = false
        _currentEquation.value = appendNumberToEquationEngine(currentEquation.value,'-')
    }
}