package com.example.advance_android_cse227

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class CustomListView: AppCompatActivity() {
    private lateinit var listView: ListView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_custom_list_view)
        listView = findViewById<ListView>(R.id.listView)

        val myitems = listOf(
            CustomListViewItemData(R.drawable.ic_launcher_foreground,"Android", "This is Android","Andy Rubin"),
            CustomListViewItemData(R.drawable.img,"IOS", "This is IOS","Steve Jobs"),
            CustomListViewItemData(R.drawable.img_2,"Web", "This is Web","Tim Berners-Lee"),
        )

        val adapter = CustomListViewAdapter(this, myitems)
        listView.adapter = adapter

        listView.setOnItemClickListener(object : AdapterView.OnItemClickListener {
            override fun onItemClick(parent: AdapterView<*>, view: View, position: Int, id: Long) {
                val item = myitems[position]
                Toast.makeText(this@CustomListView, "Clicked on ${item.name}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
