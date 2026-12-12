package com.example.calculator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Подключаем элементы интерфейса
        val etOrderSum = findViewById<EditText>(R.id.etOrderSum)
        val etDishesCount = findViewById<EditText>(R.id.etDishesCount)
        val seekBarTip = findViewById<SeekBar>(R.id.seekBarTip)
        val tvTipPercent = findViewById<TextView>(R.id.tvTipPercent)
        val tvTipValue = findViewById<TextView>(R.id.tvTipValue)
        val radioGroupDiscount = findViewById<RadioGroup>(R.id.radioGroupDiscount)
        val rbDiscount3 = findViewById<RadioButton>(R.id.rbDiscount3)
        val rbDiscount5 = findViewById<RadioButton>(R.id.rbDiscount5)
        val rbDiscount7 = findViewById<RadioButton>(R.id.rbDiscount7)
        val rbDiscount10 = findViewById<RadioButton>(R.id.rbDiscount10)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
    }
}