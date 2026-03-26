package com.unisanta.desafioindiano

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TerceiraActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_terceira)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editUrl = findViewById<EditText>(R.id.edt_Url)
        val btnSalvar = findViewById<Button>(R.id.btn_Salvar)


        btnSalvar.setOnClickListener {


            val url = editUrl.text.toString()

            if (url.isEmpty()) {
                Toast.makeText(this, "Digite uma URL", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, WebActivity::class.java)
            intent.putExtra("url", url)
            startActivity(intent)
        }

    }
}