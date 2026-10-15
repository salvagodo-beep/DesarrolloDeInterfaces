package com.example.playjuegos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val botonNewPlayer = findViewById<Button>(R.id.button1)

        botonNewPlayer.setOnClickListener {
            val intent = Intent(this, NewPlayer::class.java)
            startActivity(intent)
        }
    }
}