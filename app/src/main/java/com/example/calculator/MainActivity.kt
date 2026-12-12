package com.example.calculator

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Элементы интерфейса — поля класса (позволяют обратиться из методов)
    private lateinit var etOrderSum: EditText
    private lateinit var etDishesCount: EditText
    private lateinit var seekBarTip: SeekBar
    private lateinit var tvTipPercent: TextView
    private lateinit var tvTipValue: TextView
    private lateinit var radioGroupDiscount: RadioGroup
    private lateinit var tvTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация полей
        etOrderSum = findViewById(R.id.etOrderSum)
        etDishesCount = findViewById(R.id.etDishesCount)
        seekBarTip = findViewById(R.id.seekBarTip)
        tvTipPercent = findViewById(R.id.tvTipPercent)
        tvTipValue = findViewById(R.id.tvTipValue)
        radioGroupDiscount = findViewById(R.id.radioGroupDiscount)
        tvTotal = findViewById(R.id.tvTotal)

        // ===== Слайдер чаевых =====
        seekBarTip.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvTipPercent.text = "$progress%"
                calculateTotal()
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // ===== Количество блюд → авто-скидка =====
        etDishesCount.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                updateDiscount()
                calculateTotal()
            }
        })

        // ===== Сумма заказа → пересчёт =====
        etOrderSum.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                calculateTotal()
            }
        })
    }

    // ===== Методы класса (не локальные!) =====
    private fun updateDiscount() {
        val dishesText = etDishesCount.text.toString()

        // проверка на пустое поле
        if (dishesText.isEmpty()) {
            radioGroupDiscount.clearCheck()
            return
        }

        val dishes = dishesText.toIntOrNull()

        // проверка на некорректное число
        if (dishes == null || dishes <= 0) {
            radioGroupDiscount.clearCheck()
            return
        }

        when {
            dishes in 1..2 -> radioGroupDiscount.check(R.id.rbDiscount3)
            dishes in 3..5 -> radioGroupDiscount.check(R.id.rbDiscount5)
            dishes in 6..10 -> radioGroupDiscount.check(R.id.rbDiscount7)
            dishes > 10 -> radioGroupDiscount.check(R.id.rbDiscount10)
            else -> radioGroupDiscount.clearCheck()
        }
    }

    private fun calculateTotal() {
        val orderSumText = etOrderSum.text.toString()

        // проверка на пустое поле
        if (orderSumText.isEmpty()) {
            tvTipValue.text = "0 ₽"
            tvTotal.text = "Итого: 0 ₽"
            return
        }

        val orderSum = orderSumText.toDoubleOrNull()

        // проверка на некорректное число
        if (orderSum == null || orderSum <= 0) {
            tvTipValue.text = "0 ₽"
            tvTotal.text = "Итого: 0 ₽"
            return
        }

        val tipPercent = seekBarTip.progress
        val tipValue = orderSum * tipPercent / 100
        tvTipValue.text = "${"%.2f".format(tipValue)} ₽"

        val discountPercent = when (radioGroupDiscount.checkedRadioButtonId) {
            R.id.rbDiscount3 -> 3
            R.id.rbDiscount5 -> 5
            R.id.rbDiscount7 -> 7
            R.id.rbDiscount10 -> 10
            else -> 0
        }

        val discountValue = orderSum * discountPercent / 100
        val total = orderSum + tipValue - discountValue
        tvTotal.text = "Итого: ${"%.2f".format(total)} ₽"
    }
}