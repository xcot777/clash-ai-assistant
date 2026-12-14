
package com.clashai.assistant

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 32, 32, 32)
        layout.setBackgroundColor(Color.rgb(20, 25, 40))

        val titulo = TextView(this)
        titulo.text = "CLASH AI ASSISTANT"
        titulo.textSize = 27f
        titulo.setTextColor(Color.WHITE)
        titulo.gravity = Gravity.CENTER

        val descricao = TextView(this)
        descricao.text = "Seu assistente inteligente de Clash Royale"
        descricao.textSize = 17f
        descricao.setTextColor(Color.WHITE)
        descricao.gravity = Gravity.CENTER

        val botao = Button(this)
        botao.text = "INICIAR ASSISTENTE"

        val resultado = TextView(this)
        resultado.text = "Aguardando início..."
        resultado.textSize = 18f
        resultado.setTextColor(Color.WHITE)
        resultado.gravity = Gravity.CENTER

        botao.setOnClickListener {
            resultado.text = "Assistente iniciado! Prepare sua partida."
        }

        layout.addView(titulo)
        layout.addView(descricao)
        layout.addView(botao)
        layout.addView(resultado)

        setContentView(layout)
    }
}
