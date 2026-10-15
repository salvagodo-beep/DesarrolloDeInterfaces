package com.example.smartcalc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AlertDialog

class CalculadoraActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_calculadora)

        var modoNoche = false

        val pantalla = findViewById<android.view.View>(R.id.main)
        val pantallaOperacion = findViewById<android.widget.TextView>(R.id.pantallaOperacion)
        val pantallaResultado = findViewById<android.widget.TextView>(R.id.pantallaResultado)
        val btnTema = findViewById<Button>(R.id.btnTema)

        btnTema.setOnClickListener {
            modoNoche = !modoNoche

            if (modoNoche) {
                pantalla.setBackgroundColor(android.graphics.Color.parseColor("#121212"))
                pantallaOperacion.setTextColor(android.graphics.Color.parseColor("#BBBBBB"))
                pantallaResultado.setBackgroundColor(android.graphics.Color.parseColor("#252525"))
                pantallaResultado.setTextColor(android.graphics.Color.WHITE)
                btnTema.text = "☀️ Modo día"
                val idsBotones = intArrayOf(
                    R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                    R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
                    R.id.btn8, R.id.btn9, R.id.btnComa,
                    R.id.btnSigno, R.id.btnPorcentaje
                )

                for (id in idsBotones) {
                    val boton = findViewById<Button>(id)
                    boton.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                            android.graphics.Color.parseColor("#333333")
                        )
                    )
                    boton.setTextColor(android.graphics.Color.WHITE)
                }

                val idsOperaciones = intArrayOf(
                    R.id.btnDividir, R.id.btnMultiplicar,
                    R.id.btnRestar, R.id.btnSumar, R.id.btnIgual
                )

                for (id in idsOperaciones) {
                    val boton = findViewById<Button>(id)
                    boton.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                            android.graphics.Color.parseColor("#444444")
                        )
                    )
                    boton.setTextColor(android.graphics.Color.WHITE)
                }
            } else {
                pantalla.setBackgroundColor(android.graphics.Color.parseColor("#F4F7FC"))
                pantallaOperacion.setTextColor(android.graphics.Color.parseColor("#52647A"))
                pantallaResultado.setBackgroundColor(android.graphics.Color.WHITE)
                pantallaResultado.setTextColor(android.graphics.Color.parseColor("#17345C"))
                btnTema.text = "🌙 Modo noche"
                val idsBotones = intArrayOf(
                    R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                    R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
                    R.id.btn8, R.id.btn9, R.id.btnComa,
                    R.id.btnSigno, R.id.btnPorcentaje
                )

                for (id in idsBotones) {
                    val boton = findViewById<Button>(id)
                    boton.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                            android.graphics.Color.WHITE
                        )
                    )
                    boton.setTextColor(android.graphics.Color.parseColor("#17345C"))
                }

                val idsOperaciones = intArrayOf(
                    R.id.btnDividir, R.id.btnMultiplicar,
                    R.id.btnRestar, R.id.btnSumar, R.id.btnIgual
                )

                for (id in idsOperaciones) {
                    val boton = findViewById<Button>(id)
                    boton.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                            android.graphics.Color.parseColor("#2F66E5")
                        )
                    )
                    boton.setTextColor(android.graphics.Color.WHITE)
                }
            }
        }

        val btnAyuda = findViewById<Button>(R.id.btnAyuda)

        btnAyuda.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Ayuda de SmartCalc")
                .setMessage(
                    "• Números: permiten seleccionar cifras.\n\n" +
                            "• C: sirve para limpiar la pantalla.\n\n" +
                            "• Operaciones: muestran los botones para sumar, " +
                            "restar, multiplicar y dividir.\n\n" +
                            "• Modo día/noche: cambia los colores de la aplicación.\n\n" +
                            "• SALIR: permite ir a la pantalla de despedida."
                )
                .setPositiveButton("Entendido", null)
                .show()
        }

        val numeros = intArrayOf(
            R.id.btn0,
            R.id.btn1,
            R.id.btn2,
            R.id.btn3,
            R.id.btn4,
            R.id.btn5,
            R.id.btn6,
            R.id.btn7,
            R.id.btn8,
            R.id.btn9
        )

        for (id in numeros) {
            val boton = findViewById<Button>(id)

            boton.setOnClickListener {
                boton.playSoundEffect(android.view.SoundEffectConstants.CLICK)
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets


        }
        val btnSalir = findViewById<Button>(R.id.btnSalir)

        btnSalir.setOnClickListener {
            val intent = Intent(this, DespedidaActivity::class.java)
            startActivity(intent)
        }



    }

}