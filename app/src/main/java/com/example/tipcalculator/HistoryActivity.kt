package com.example.tipcalculator

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val tvCount = findViewById<TextView>(R.id.tvCount)
        val listView = findViewById<ListView>(R.id.listView)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)
        val btnBack = findViewById<Button>(R.id.btnBack)
        val btnClear = findViewById<Button>(R.id.btnClear)

        tvCount.text = "${MainActivity.history.size} calcul(s) sauvegardé(s)"

        if (MainActivity.history.isEmpty()) {
            listView.visibility = ListView.GONE
            tvEmpty.visibility = TextView.VISIBLE
        } else {
            val adapter = ArrayAdapter(
                this,
                android.R.layout.simple_list_item_1,
                MainActivity.history
            )
            listView.adapter = adapter
            listView.visibility = ListView.VISIBLE
            tvEmpty.visibility = TextView.GONE
        }

        btnBack.setOnClickListener {
            finish()
        }

        btnClear.setOnClickListener {
            MainActivity.history.clear()
            Toast.makeText(this, "Historique effacé!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}