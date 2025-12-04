package com.example.space_ship_game

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.space_ship_game.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        // נניח שיש לך ImageView ב-XML עם ה-ID: alienImageView

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val alienImageView = binding.soliderShip41

        Glide.with(this)
            .load(R.drawable.pickle_rick_sticker) // השם של הקובץ ששמרת ב-drawable
            .into(alienImageView)
    }
}