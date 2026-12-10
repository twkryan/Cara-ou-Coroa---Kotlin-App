package com.ryan.caraoucoroa

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    private var acertos = 0
    private var erros = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val txtCara = findViewById<TextView>(R.id.rbCara)
        val txtCoroa = findViewById<TextView>(R.id.rbCoroa)
        val imgMoeda = findViewById<ImageView>(R.id.imgMoeda)
        val rgEscolha = findViewById<RadioGroup>(R.id.rgEscolha)
        val btnjogar = findViewById<Button>(R.id.btnJogar)
        val btnReiniciar = findViewById<Button>(R.id.btnReiniciar)
        val txtAcertos = findViewById<TextView>(R.id.txtAcertos)
        val txtErros = findViewById<TextView>(R.id.txtErros)

        btnjogar.setOnClickListener {
            val escolha = if (rgEscolha.checkedRadioButtonId == R.id.rbCara){
                0
            }else{
                1
            }

            val sorteio = Random.nextInt(until = 2)
            if (sorteio == 0){
                imgMoeda.setImageResource(R.drawable.cara)
            }else{
                imgMoeda.setImageResource(R.drawable.coroa)
            }

            if(escolha == sorteio){
                acertos++
            }else{
                erros++
            }
            txtAcertos.text = "Acertos: $acertos"
            txtErros.text = "Erros: $erros"

        }



    }
}