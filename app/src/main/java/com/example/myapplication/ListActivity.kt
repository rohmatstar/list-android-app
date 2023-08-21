package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

@Suppress("DEPRECATION")
class ListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val backButton = findViewById<Button>(R.id.backButton)
        backButton.setOnClickListener {
            onBackPressed()
        }

        val listView = findViewById<ListView>(R.id.listView)
        val listArray = arrayOf("List 1", "List 2", "List 3")

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, listArray)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedListItem = listArray[position]
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("selectedItem", selectedListItem)
            startActivity(intent)
        }
    }
}