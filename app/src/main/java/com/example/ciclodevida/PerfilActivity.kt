package com.example.ciclodevida

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class PerfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)
        Log.i("CicloVida", "onCreate PerfilActivity")

        val edtNome = findViewById<EditText>(R.id.edtNome)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val btnProximo = findViewById<Button>(R.id.btnProximo)

        btnProximo.setOnClickListener {
            val intent = Intent(this, EnderecoActivity::class.java)
            intent.putExtra("nome", edtNome.text.toString())
            intent.putExtra("email", edtEmail.text.toString())
            startActivity(intent)
        }
    }

    override fun onStart() { super.onStart(); Log.i("CicloVida", "onStart PerfilActivity") }
    override fun onResume() { super.onResume(); Log.i("CicloVida", "onResume PerfilActivity") }
    override fun onPause() { super.onPause(); Log.i("CicloVida", "onPause PerfilActivity") }
    override fun onStop() { super.onStop(); Log.i("CicloVida", "onStop PerfilActivity") }
    override fun onRestart() { super.onRestart(); Log.i("CicloVida", "onRestart PerfilActivity") }
    override fun onDestroy() { super.onDestroy(); Log.i("CicloVida", "onDestroy PerfilActivity") }
}
