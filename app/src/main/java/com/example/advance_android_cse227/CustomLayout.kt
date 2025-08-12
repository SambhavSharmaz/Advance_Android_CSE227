package com.example.advance_android_cse227

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class CustomLayout : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_custom_layout)
        var widthinput = findViewById<EditText>(R.id.widthinput)
        var heightinput = findViewById<EditText>(R.id.heightinput)
        var output = findViewById<TextView>(R.id.output)
        var calculatebtn = findViewById<TextView>(R.id.calculatebtn)
        var a = 10;
        var b =20;
        var sum = a + b;
        println(sum)
        calculatebtn.setOnClickListener {
            val width = widthinput.text.toString().toInt()
            val height = heightinput.text.toString().toInt()
            val area = width * height
            output.text = area.toString()
        }
    }
}