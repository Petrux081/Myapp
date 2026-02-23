package com.example.myapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : ComponentActivity() {

    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG, "-> onCreate: App iniciado")

        val tvMensagem: TextView = findViewById(R.id.tvMensagem)
        val btnMudar: Button = findViewById(R.id.btnMudar)
        Log.d(TAG, "-> Views encontradas com sucesso")

        var cliques = 0

        btnMudar.setOnClickListener {
            cliques++
            Log.i(TAG, "-> Botão clicado! Total: $cliques ")
            tvMensagem.text = "Cliques: $cliques"
        }
    }
    override fun onStart() {
            super.onStart()
            Log.d(TAG,"->onStart: Tela visivel")
        }

    override fun onResume() {
            super.onResume()
            Log.d(TAG, "->onResume: App em foco")
        }

    override fun onPause() {
            super.onPause()
            Log.d(TAG, "-> onPause: Perdeu foco")
        }

}
