package com.example.space_ship_game

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.space_ship_game.databinding.ActivityMainBinding
import java.util.Random
import java.util.Timer
import java.util.TimerTask






class MainActivity : AppCompatActivity() {
    val ROWS = 5
    val COLS = 3
    var shipCol = 1
    lateinit var gameMatrix: Array<Array<ImageView?>?>

    private lateinit var binding: ActivityMainBinding

    var currentCol: Int = -1 // איזו עמודה נבחרה (0, 1 או 2)
    var currentRow: Int = -1 // באיזו שורה החייזר כרגע
    lateinit var gameTimer: Timer
    lateinit var random: Random

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        matrixInit()
        showPlayerAvatar()
        startFalling()


    }

    private fun showPlayerAvatar(){
        val alienImageView = binding.soliderShip41
        Glide.with(this)
            .load(R.drawable.pickle_rick_sticker) // השם של הקובץ ששמרת ב-drawable
            .into(alienImageView)
    }

    private fun matrixInit(){
        gameMatrix = Array<Array<ImageView?>?>(ROWS) { arrayOfNulls<ImageView>(COLS) }
        gameMatrix[0]?.set(0, binding.solider00);
        gameMatrix[0]?.set(1, binding.solider01);
        gameMatrix[0]?.set(2, binding.solider02);
        gameMatrix[1]?.set(0, binding.solider10);
        gameMatrix[1]?.set(1, binding.solider11);
        gameMatrix[1]?.set(2, binding.solider12);
        gameMatrix[2]?.set(0, binding.solider20);
        gameMatrix[2]?.set(1, binding.solider21Center);
        gameMatrix[2]?.set(2, binding.solider22);
        gameMatrix[3]?.set(0, binding.solider30);
        gameMatrix[3]?.set(1, binding.solider31);
        gameMatrix[3]?.set(2, binding.solider32);
        gameMatrix[4]?.set(0, binding.soliderShip40);
        gameMatrix[4]?.set(1, binding.soliderShip41);
        gameMatrix[4]?.set(2, binding.soliderShip42);

        for (row in gameMatrix) {
            row?.forEach { imageView ->
                if (imageView != gameMatrix[4]?.get(1)) {
                    imageView?.visibility = View.INVISIBLE
                }
            }
        }
    }

    private fun startFalling() {
        random = Random()
        // 1. הגרלת עמודה
        currentCol = random.nextInt(3) // יחזיר 0, 1 או 2
        currentRow = 0 // מתחילים מהשורה הראשונה למעלה


        // 2. הפעלת הטיימר
        gameTimer = Timer()
        gameTimer.schedule(object : TimerTask() {
            override fun run() {
                // הריצה של הטיימר היא ברקע (Thread נפרד)
                // חייבים לחזור ל-Main Thread כדי לגעת ב-UI
                runOnUiThread(object : Runnable {
                    override fun run() {
                        updateAlienPosition()
                    }

                    private fun updateAlienPosition() {
                        if (currentRow > 0) {
                            gameMatrix[currentRow - 1]?.get(currentCol)?.setVisibility(View.INVISIBLE);
                        }

                        if (currentRow >= 5) {
                            gameTimer.cancel()
                            return;
                        }

                        gameMatrix[currentRow]?.get(currentCol)?.setVisibility(View.VISIBLE)

                        currentRow++

                    }
                })
            }
        }, 0, 1000)
    }

    private  fun movementButtons(){
        binding.btnArrowLeft.setOnClickListener {}


        binding.btnArrowRight.setOnClickListener {}
    }
}