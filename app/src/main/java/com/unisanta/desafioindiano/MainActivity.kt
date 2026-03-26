package com.unisanta.desafioindiano

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        val edtUsuario = findViewById<EditText>(R.id.edt_Usuario)
        val edtSenha = findViewById<EditText>(R.id.edt_Senha)

        val btnCad = findViewById<Button>(R.id.btn_Cadastro)
        val btnEnt = findViewById<Button>(R.id.btn_Entrar)

        var usuario="rayan"
        var senha="123"


        btnEnt.setOnClickListener {

            val intent = Intent(this, TerceiraActivity::class.java)
            startActivity(intent)
        }

        btnCad.setOnClickListener {

            val intent = Intent(this, SegundaActivity::class.java)
            startActivity(intent)
        }



    }
}