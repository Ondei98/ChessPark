package com.project.chesspark

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class PlayGamesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_play_games)

        val game1Button: Button = findViewById(R.id.button_game1)

        game1Button.setOnClickListener {
            val intent = Intent(this, Game1Activity::class.java)
            startActivity(intent)
        }
    }
}
