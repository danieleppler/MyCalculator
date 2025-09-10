package com.example.mycalculator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.lifecycleScope
import com.example.mycalculator.databinding.FragmentCalculatorBinding
import kotlinx.coroutines.launch

class CalculatorFragment :Fragment(){

    private val calculatorViewModel : CalculatorViewModel by viewModels()
    private lateinit var binding : FragmentCalculatorBinding


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentCalculatorBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val numberButtons = listOf(
            binding.btn0 to '0',
            binding.btn1 to '1',
            binding.btn2 to '2',
            binding.btn3 to '3',
            binding.btn4 to '4',
            binding.btn5 to '5',
            binding.btn6 to '6',
            binding.btn7 to '7',
            binding.btn8 to '8',
            binding.btn9 to '9',
        )

        val operatorsButtons = listOf(
            binding.btnAdd to '+',
            binding.btnDivide to '÷',
            binding.btnPercent to '%' ,
            binding.btnMultiply to '×'
        )

        binding.btnSubtract.setOnClickListener{
            calculatorViewModel.appendSubtractToEquation()
        }

        numberButtons.forEach{(button,value) ->
            button.setOnClickListener{
                calculatorViewModel.appendNumberToEquation(value)
            }
        }

        operatorsButtons.forEach{(button,value) ->
            button.setOnClickListener{
                calculatorViewModel.appendOperatorToEquation(value)
            }
        }

        binding.btnParentheses.setOnClickListener{
            calculatorViewModel.appendParenthesesToEquation()
        }

        binding.btnClear.setOnClickListener{
            calculatorViewModel.clearEquation()
        }

        binding.btnDelete.setOnClickListener{
            calculatorViewModel.deleteLastCharFromEquation()
        }

        binding.btnDecimal.setOnClickListener{
            calculatorViewModel.appendDecimalToEquation()
        }

        binding.btnEquals.setOnClickListener{
            calculatorViewModel.calculateEquation()
        }

        lifecycleScope.launch {
            calculatorViewModel.currentEquation.collect{ text ->
                binding.tvResult.text = text
            }
        }

    }
}