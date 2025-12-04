package com.example.space_ship_game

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
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        binding = MainMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val alienImageView = binding.bkMainMenu

        Glide.with(this)
            .load(R.drawable.bk_loop_space) // השם של הקובץ ששמרת ב-drawable
            .into(alienImageView)
    }
}
