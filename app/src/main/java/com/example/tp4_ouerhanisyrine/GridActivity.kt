package com.example.tp4_ouerhanisyrine

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.GridView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class GridActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_grid)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val tvSelected = findViewById<TextView>(R.id.tv_selected)
        val grid = findViewById<GridView>(R.id.grid_cities)
        val button = findViewById<Button>(R.id.button)
        grid.numColumns = 2
        val villes = arrayOf(
            "Tunis", "Sousse", "Sfax", "Monastir", "Bizerte",
            "Nabeul", "Kairouan", "Gabès", "Gafsa", "Mahdia"
        )
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, villes)
        grid.adapter = adapter
        grid.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val selectedCity = villes[position]
            tvSelected.text = getString(R.string.selected_city_format, selectedCity)
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("http://www.google.fr/search?q=$selectedCity"))
            startActivity(intent)
        }
        button.setOnClickListener {
            val intent = Intent(this, WorldActivity::class.java)
            startActivity(intent)
        }
    }
}
