package com.example.android_les2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import com.example.android_les2.SecondActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextMessage = findViewById<EditText>(R.id.editTextMessage)
        val buttonOpenSecond = findViewById<Button>(R.id.buttonOpenSecond)
        val buttonCall = findViewById<Button>(R.id.buttonCall)
        val buttonShare = findViewById<Button>(R.id.buttonShare)

        // Явный Intent
        buttonOpenSecond.setOnClickListener {
            val text = editTextMessage.text.toString()

            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("message", text)
            startActivity(intent)

        }

        // Неявный Intent (звонок)
        buttonCall.setOnClickListener {
            val phone = editTextMessage.text.toString().trim()  // trim() убрать пробелы

            if (phone.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_DIAL)
                intent.data = Uri.parse("tel:$phone")
                startActivity(intent)
            }
        }

        // Системный Intent
        buttonShare.setOnClickListener {
            val text = editTextMessage.text.toString()

            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, text)

            startActivity(Intent.createChooser(intent, "Поделиться через"))
        }
    }
}