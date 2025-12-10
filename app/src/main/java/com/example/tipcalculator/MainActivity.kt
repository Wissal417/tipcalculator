package com.example.tipcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        val history = ArrayList<String>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etAmount = findViewById<EditText>(R.id.etAmount)
        val radioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnHistory = findViewById<Button>(R.id.btnHistory)

        var lastCalculation = ""

        btnCalculate.setOnClickListener {
            val amountText = etAmount.text.toString()

            if (amountText.isEmpty()) {
                Toast.makeText(this, "Entrez un montant!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = amountText.toDouble()

            val tipPercent = when (radioGroup.checkedRadioButtonId) {
                R.id.radio10 -> 10
                R.id.radio15 -> 15
                R.id.radio20 -> 20
                else -> 15
            }

            val tip = amount * tipPercent / 100
            val total = amount + tip

            lastCalculation = "Montant: ${String.format("%.2f", amount)} DT\n" +
                    "Pourboire ($tipPercent%): ${String.format("%.2f", tip)} DT\n" +
                    "Total: ${String.format("%.2f", total)} DT"

            tvResult.text = lastCalculation
        }

        btnSave.setOnClickListener {
            if (lastCalculation.isEmpty()) {
                Toast.makeText(this, "Calculez d'abord!", Toast.LENGTH_SHORT).show()
            } else {
                history.add(lastCalculation)
                Toast.makeText(this, "Calcul sauvegardé!", Toast.LENGTH_SHORT).show()
            }
        }

        btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }
    }
}