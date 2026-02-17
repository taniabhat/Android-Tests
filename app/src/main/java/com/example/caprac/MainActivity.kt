package com.example.caprac

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val value1 = findViewById<EditText>(R.id.editTextText)
        val value2 = findViewById<EditText>(R.id.editTextText2)
        val btn = findViewById<Button>(R.id.button1)
        val btn2 = findViewById<Button>(R.id.button2)

        btn.setOnClickListener {
            if (value1.text.isEmpty() || value2.text.isEmpty()) {
                Toast.makeText(this, "Error logging in", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Success", Toast.LENGTH_SHORT).show()
            }
        }
        btn2.setOnClickListener {
            value1.text.clear()
            value2.text.clear()
        }
    }
}