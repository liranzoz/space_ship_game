package com.example.space_ship_game

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.space_ship_game.databinding.ActivityRecordsBinding
import com.example.space_ship_game.databinding.MainMenuBinding

class RecordsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecordsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_records)
        binding = ActivityRecordsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        MusicManager.init(this)
        backToMenu()
        showBackground()
    }

    fun showBackground(){
        val alienImageView = binding.bkRecords
        Glide.with(this)
            .load(R.drawable.bk_loop_space) // השם של הקובץ ששמרת ב-drawable
            .into(alienImageView)
    }


    fun backToMenu(){
        binding.btnBackToMenu.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)
            startActivity(intent)
        }
    }
}