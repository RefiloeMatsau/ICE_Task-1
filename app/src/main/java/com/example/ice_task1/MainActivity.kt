package com.example.ice_task1

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.ice_task1.R

class MainActivity : AppCompatActivity() {

    lateinit var num1: EditText
    lateinit var num2: EditText

    lateinit var btnAdd: Button
    lateinit var btnSubtract: Button
    lateinit var btnMultiply: Button
    lateinit var btnDivide: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        num1 = findViewById(R.id.num1)
        num2 = findViewById(R.id.num2)

        btnAdd = findViewById(R.id.btnAdd)
        btnSubtract = findViewById(R.id.btnSubtract)
        btnMultiply = findViewById(R.id.btnMultiply)
        btnDivide = findViewById(R.id.btnDivide)

        btnAdd.setOnClickListener { calculate("+") }
        btnSubtract.setOnClickListener { calculate("-") }
        btnMultiply.setOnClickListener { calculate("*") }
        btnDivide.setOnClickListener { calculate("/") }
    }

    private fun calculate(operation: String) {

        if (num1.text.isEmpty() || num2.text.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show()
            return
        }

        val number1 = num1.text.toString().toDouble()
        val number2 = num2.text.toString().toDouble()

        val result = when(operation) {
            "+" -> number1 + number2
            "-" -> number1 - number2
            "*" -> number1 * number2
            "/" -> {
                if(number2 == 0.0){
                    Toast.makeText(this,"Cannot divide by zero",Toast.LENGTH_SHORT).show()
                    return
                }
                number1 / number2
            }
            else -> 0.0
        }

        Toast.makeText(this,"Result: $result",Toast.LENGTH_LONG).show()
    }
}