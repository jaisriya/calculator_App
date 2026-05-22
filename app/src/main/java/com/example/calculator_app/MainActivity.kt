package com.example.calculator_app

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var textView1: TextView

    var first = 0.0
    var second = 0.0
    var operator = ""
    var isNewNumber = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textView1 = findViewById(R.id.textView1)

        val btn0 = findViewById<Button>(R.id.btn0)
        val btn00 = findViewById<Button>(R.id.btn00)
        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)
        val btnMul = findViewById<Button>(R.id.btnMul)
        val btnDiv = findViewById<Button>(R.id.btnDiv)

        val btnEqual = findViewById<Button>(R.id.btnEqual)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val btnDot = findViewById<Button>(R.id.btnDot)
        val btnPercent = findViewById<Button>(R.id.btnPercent)
        val btnBack = findViewById<Button>(R.id.btnBack)

        btn0.setOnClickListener { addNumber("0") }
        btn00.setOnClickListener { addNumber("00") }
        btn1.setOnClickListener { addNumber("1") }
        btn2.setOnClickListener { addNumber("2") }
        btn3.setOnClickListener { addNumber("3") }
        btn4.setOnClickListener { addNumber("4") }
        btn5.setOnClickListener { addNumber("5") }
        btn6.setOnClickListener { addNumber("6") }
        btn7.setOnClickListener { addNumber("7") }
        btn8.setOnClickListener { addNumber("8") }
        btn9.setOnClickListener { addNumber("9") }

        btnDot.setOnClickListener {
            if (!textView1.text.toString().contains(".")) {
                addNumber(".")
            }
        }

        btnAdd.setOnClickListener { selectOperator("+") }
        btnSub.setOnClickListener { selectOperator("-") }
        btnMul.setOnClickListener { selectOperator("*") }
        btnDiv.setOnClickListener { selectOperator("/") }

        btnEqual.setOnClickListener {
            second = textView1.text.toString().toDouble()

            val result = when (operator) {
                "+" -> first + second
                "-" -> first - second
                "*" -> first * second
                "/" -> first / second
                else -> second
            }

            textView1.text = result.toString()
            isNewNumber = true
        }

        btnClear.setOnClickListener {
            textView1.text = "0"
            first = 0.0
            second = 0.0
            operator = ""
            isNewNumber = true
        }

        btnBack.setOnClickListener {
            val txt = textView1.text.toString()
            if (txt.length > 1) {
                textView1.text = txt.dropLast(1)
            } else {
                textView1.text = "0"
                isNewNumber = true
            }
        }

        btnPercent.setOnClickListener {
            val num = textView1.text.toString().toDouble()
            textView1.text = (num / 100).toString()
            isNewNumber = true
        }
    }

    fun addNumber(num: String) {
        if (isNewNumber || textView1.text.toString() == "0") {
            textView1.text = num
            isNewNumber = false
        } else {
            textView1.append(num)
        }
    }

    fun selectOperator(op: String) {
        first = textView1.text.toString().toDouble()
        operator = op
        isNewNumber = true
    }
}