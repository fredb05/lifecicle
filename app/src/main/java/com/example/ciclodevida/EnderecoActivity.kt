package com.example.ciclodevida

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class EnderecoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_endereco)
        Log.i("CicloVida", "onCreate EnderecoActivity")

        val edtRua = findViewById<EditText>(R.id.edtRua)
        val edtCidade = findViewById<EditText>(R.id.edtCidade)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)
        val btnProximo = findViewById<Button>(R.id.btnProximo)

        val nome = intent.getStringExtra("nome")
        val email = intent.getStringExtra("email")

        btnVoltar.setOnClickListener { finish() }

        btnProximo.setOnClickListener {
            val intent = Intent(this, PreferenciasActivity::class.java)
            intent.putExtra("nome", nome)
            intent.putExtra("email", email)
            intent.putExtra("rua", edtRua.text.toString())
            intent.putExtra("cidade", edtCidade.text.toString())
            startActivity(intent)
        }
    }

    override fun onStart() { super.onStart(); Log.i("CicloVida", "onStart EnderecoActivity") }
    override fun onResume() { super.onResume(); Log.i("CicloVida", "onResume EnderecoActivity") }
    override fun onPause() { super.onPause(); Log.i("CicloVida", "onPause EnderecoActivity") }
    override fun onStop() { super.onStop(); Log.i("CicloVida", "onStop EnderecoActivity") }
    override fun onRestart() { super.onRestart(); Log.i("CicloVida", "onRestart EnderecoActivity") }
    override fun onDestroy() { super.onDestroy(); Log.i("CicloVida", "onDestroy EnderecoActivity") }
}
