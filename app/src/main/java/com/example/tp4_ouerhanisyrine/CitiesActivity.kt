package com.example.tp4_ouerhanisyrine

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CitiesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cities)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tvSelected = findViewById<TextView>(R.id.tv_selected)
        val list = findViewById<ListView>(R.id.list)
        val button = findViewById<Button>(R.id.button)
        val pays = arrayOf("Portugal","Espagne","France","Italie","Allemagne","Autriche","Suisse",
            "Denmark","Suède","Norvège","Finlande","Icelande","Turquie","Grèce","Chypre","Luxembourg",
            "Russie","Ukraine","Serbie","Bosnie")
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, pays)
        list.adapter = adapter
        list.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val selectedCity = pays[position]
            tvSelected.text = getString(R.string.selected_city_format, selectedCity)
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("http://www.google.fr/search?q=$selectedCity"))
            startActivity(intent)
        }
        button.setOnClickListener {
            val intent = Intent(this, GridActivity::class.java)
            startActivity(intent)
        }
    }
}
