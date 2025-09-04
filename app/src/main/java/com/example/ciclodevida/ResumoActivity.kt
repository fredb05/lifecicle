package com.example.ciclodevida

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ResumoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumo)
        Log.i("CicloVida", "onCreate ResumoActivity")

        val txtResumo = findViewById<TextView>(R.id.txtResumo)
        val btnEditar = findViewById<Button>(R.id.btnEditar)
        val btnFinalizar = findViewById<Button>(R.id.btnFinalizar)

        val nome = intent.getStringExtra("nome") ?: ""
        val email = intent.getStringExtra("email") ?: ""
        val rua = intent.getStringExtra("rua") ?: ""
        val cidade = intent.getStringExtra("cidade") ?: ""
        val newsletter = intent.getStringExtra("newsletter") ?: "false"
        val tema = intent.getStringExtra("tema") ?: "Claro"

        txtResumo.text = "Nome: $nome\nEmail: $email\nRua: $rua\nCidade: $cidade\nNewsletter: $newsletter\nTema: $tema"

        btnEditar.setOnClickListener { finish() }

        btnFinalizar.setOnClickListener {
            val prefs = getSharedPreferences("dados", Context.MODE_PRIVATE)
            val editor = prefs.edit()
            editor.putString("nome", nome)
            editor.putString("email", email)
            editor.putString("rua", rua)
            editor.putString("cidade", cidade)
            editor.putString("newsletter", newsletter)
            editor.putString("tema", tema)
            editor.apply()
            Toast.makeText(this, "Salvo com sucesso!", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onStart() { super.onStart(); Log.i("CicloVida", "onStart ResumoActivity") }
    override fun onResume() { super.onResume(); Log.i("CicloVida", "onResume ResumoActivity") }
    override fun onPause() { super.onPause(); Log.i("CicloVida", "onPause ResumoActivity") }
    override fun onStop() { super.onStop(); Log.i("CicloVida", "onStop ResumoActivity") }
    override fun onRestart() { super.onRestart(); Log.i("CicloVida", "onRestart ResumoActivity") }
    override fun onDestroy() { super.onDestroy(); Log.i("CicloVida", "onDestroy ResumoActivity") }
}
