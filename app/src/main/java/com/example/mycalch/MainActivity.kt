package com.example.mycalch

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var display: EditText
    private var currentNumber = ""
    private var operator = ""
    private var firstNumber = 0.0
    private var isNewOperation = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.display)

        val numberButtons = listOf(
            R.id.button_0, R.id.button_1, R.id.button_2, R.id.button_3,
            R.id.button_4, R.id.button_5, R.id.button_6, R.id.button_7,
            R.id.button_8, R.id.button_9
        )

        numberButtons.forEach { buttonId ->
            val button = findViewById<Button>(buttonId)
            button.setOnClickListener {
                onNumberClick(button.text.toString())
            }
        }

        setButtonListener(R.id.button_add, "+")
        setButtonListener(R.id.button_subtract, "-")
        setButtonListener(R.id.button_multiply, "*")
        setButtonListener(R.id.button_divide, "/")

        findViewById<Button>(R.id.button_equals).setOnClickListener {
            calculateResult()
        }

        findViewById<Button>(R.id.button_clear).setOnClickListener {
            clearCalculator()
        }

        findViewById<Button>(R.id.button_delete).setOnClickListener {
            deleteLastCharacter()
        }

        findViewById<Button>(R.id.button_decimal).setOnClickListener {
            addDecimalPoint()
        }
    }

    private fun setButtonListener(buttonId: Int, operation: String) {
        findViewById<Button>(buttonId).setOnClickListener {
            setOperator(operation)
        }
    }

    private fun onNumberClick(number: String) {
        if (isNewOperation) {
            currentNumber = number
            isNewOperation = false
        } else {
            currentNumber += number
        }
        updateDisplay()
    }

    private fun setOperator(op: String) {
        if (currentNumber.isNotEmpty()) {
            firstNumber = currentNumber.toDouble()
            operator = op
            currentNumber = ""
        }
    }

    private fun calculateResult() {
        if (currentNumber.isNotEmpty() && operator.isNotEmpty()) {
            val secondNumber = currentNumber.toDouble()
            var result = 0.0

            when (operator) {
                "+" -> result = firstNumber + secondNumber
                "-" -> result = firstNumber - secondNumber
                "*" -> result = firstNumber * secondNumber
                "/" -> {
                    if (secondNumber != 0.0) {
                        result = firstNumber / secondNumber
                    } else {
                        display.setText("Ошибка")
                        return
                    }
                }
            }

            currentNumber = if (result % 1 == 0.0) {
                result.toInt().toString()
            } else {
                String.format(Locale.US, "%.2f", result)
            }

            updateDisplay()
            operator = ""
            isNewOperation = true
        }
    }

    private fun clearCalculator() {
        currentNumber = ""
        operator = ""
        firstNumber = 0.0
        display.setText("0")
        isNewOperation = true
    }

    private fun deleteLastCharacter() {
        if (currentNumber.isNotEmpty()) {
            currentNumber = currentNumber.dropLast(1)
            if (currentNumber.isEmpty()) {
                display.setText("0")
            } else {
                updateDisplay()
            }
        }
    }

    private fun addDecimalPoint() {
        if (!currentNumber.contains(".")) {
            currentNumber = if (currentNumber.isEmpty()) {
                "0."
            } else {
                "$currentNumber."
            }
            updateDisplay()
        }
    }

    private fun updateDisplay() {
        display.setText(currentNumber)
    }
}