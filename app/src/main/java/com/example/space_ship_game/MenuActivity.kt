package com.example.space_ship_game

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.space_ship_game.databinding.ActivityMainBinding
import com.example.space_ship_game.databinding.MainMenuBinding

class MenuActivity : AppCompatActivity() {

    private lateinit var binding: MainMenuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.main_menu)
        binding = MainMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)
        MusicManager.init(this)
        showBackground()
        MusicManager.startThemeSound(R.raw.snd_rick_and_morty_theme_song)
        startGame()
        showRecords()
    }

    override fun onStop() {
        super.onStop()
        MusicManager.onActivityStop()
    }


    private fun showBackground(){
        val alienImageView = binding.bkMainMenu
        Glide.with(this)
            .load(R.drawable.bk_loop_space) // השם של הקובץ ששמרת ב-drawable
            .into(alienImageView)
    }

    private fun startGame(){
        binding.btnStartGame.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    private fun showRecords(){
        binding.btnRecords.setOnClickListener {
            val intent = Intent(this, RecordsActivity::class.java)
            startActivity(intent)
        }
    }
}

