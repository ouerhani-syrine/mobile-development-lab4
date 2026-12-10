package com.example.tp4_ouerhanisyrine

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class WorldActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_world)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val spinnerContinent = findViewById<Spinner>(R.id.spinner_continent)
        val spinnerPays = findViewById<Spinner>(R.id.spinner_pays)
        val tvResult = findViewById<TextView>(R.id.tv_result)
        val btnWiki = findViewById<Button>(R.id.btn_wiki)
        val continentAdapter = ArrayAdapter.createFromResource(this, R.array.Continents, android.R.layout.simple_spinner_item)
        continentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerContinent.adapter = continentAdapter
        spinnerContinent.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val arrayRes = when (position) {
                    0 -> R.array.PaysAfr
                    1 -> R.array.PaysEur
                    2 -> R.array.PaysAsie
                    3 -> R.array.PaysOc
                    4 -> R.array.PaysAm
                    else -> R.array.PaysAfr
                }
                val paysAdapter = ArrayAdapter.createFromResource(this@WorldActivity, arrayRes, android.R.layout.simple_spinner_item)
                paysAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                spinnerPays.adapter = paysAdapter
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        spinnerPays.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val continent = spinnerContinent.selectedItem?.toString() ?: ""
                val pays = spinnerPays.selectedItem?.toString() ?: ""
                val resultText = "Continent $continent; Pays $pays"
                tvResult.text = resultText
                Toast.makeText(this@WorldActivity, resultText, Toast.LENGTH_SHORT).show()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        btnWiki.setOnClickListener {
            val pays = spinnerPays.selectedItem?.toString() ?: ""
            if (pays.isNotEmpty()) {
                val wikiUrl = "https://fr.wikipedia.org/wiki/$pays"
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(wikiUrl))
                startActivity(intent)
            }
        }
    }
}
