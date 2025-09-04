package com.example.ciclodevida

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PreferenciasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferencias)
        Log.i("CicloVida", "onCreate PreferenciasActivity")

        val checkNewsletter = findViewById<CheckBox>(R.id.chkNewsletter)
        val spinnerTema = findViewById<Spinner>(R.id.spinnerTema)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        val btnProximo = findViewById<Button>(R.id.btnProximo)

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf("Claro", "Escuro"))
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerTema.adapter = adapter

        val nome = intent.getStringExtra("nome")
        val email = intent.getStringExtra("email")
        val rua = intent.getStringExtra("rua")
        val cidade = intent.getStringExtra("cidade")

        btnVoltar.setOnClickListener { finish() }

        btnProximo.setOnClickListener {
            val intent = Intent(this, ResumoActivity::class.java)
            intent.putExtra("nome", nome)
            intent.putExtra("email", email)
            intent.putExtra("rua", rua)
            intent.putExtra("cidade", cidade)
            intent.putExtra("newsletter", checkNewsletter.isChecked.toString())
            intent.putExtra("tema", spinnerTema.selectedItem.toString())
            startActivity(intent)
        }
    }

    override fun onStart() { super.onStart(); Log.i("CicloVida", "onStart PreferenciasActivity") }
    override fun onResume() { super.onResume(); Log.i("CicloVida", "onResume PreferenciasActivity") }
    override fun onPause() { super.onPause(); Log.i("CicloVida", "onPause PreferenciasActivity") }
    override fun onStop() { super.onStop(); Log.i("CicloVida", "onStop PreferenciasActivity") }
    override fun onRestart() { super.onRestart(); Log.i("CicloVida", "onRestart PreferenciasActivity") }
    override fun onDestroy() { super.onDestroy(); Log.i("CicloVida", "onDestroy PreferenciasActivity") }
}
