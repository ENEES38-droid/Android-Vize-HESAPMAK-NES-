package com.example.hesapmaknes

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumber1 = findViewById<EditText>(R.id.etNumber1)
        val etNumber2 = findViewById<EditText>(R.id.etNumber2)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSubtract = findViewById<Button>(R.id.btnSubtract)
        val btnMultiply = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        fun getNumbers(): Pair<Double?, Double?> {
            val text1 = etNumber1.text.toString()
            val text2 = etNumber2.text.toString()


            val number1 = text1.toDoubleOrNull()
            val number2 = text2.toDoubleOrNull()

            if (number1 == null || number2 == null) {
                Toast.makeText(this, "Lütfen iki sayıyı da düzgün girin", Toast.LENGTH_SHORT).show()
            }

            return Pair(number1, number2)
        }

        btnAdd.setOnClickListener {
            val (n1, n2) = getNumbers()
            if (n1 != null && n2 != null) {
                val result = n1 + n2
                tvResult.text = "Sonuç: $result"
            }
        }

        btnSubtract.setOnClickListener {
            val (n1, n2) = getNumbers()
            if (n1 != null && n2 != null) {
                val result = n1 - n2
                tvResult.text = "Sonuç: $result"
            }
        }

        btnMultiply.setOnClickListener {
            val (n1, n2) = getNumbers()
            if (n1 != null && n2 != null) {
                val result = n1 * n2
                tvResult.text = "Sonuç: $result"
            }
        }

        btnDivide.setOnClickListener {
            val (n1, n2) = getNumbers()
            if (n1 != null && n2 != null) {
                if (n2 == 0.0) {
                    Toast.makeText(this, "0'a bölünmez 🙂", Toast.LENGTH_SHORT).show()
                } else {
                    val result = n1 / n2
                    tvResult.text = "Sonuç: $result"
                }
            }
        }
    }
}