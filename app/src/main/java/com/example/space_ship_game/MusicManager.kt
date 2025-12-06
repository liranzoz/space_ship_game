package com.example.space_ship_game

import android.content.Context
import android.media.MediaPlayer

object MusicManager {

    private var themeSound: MediaPlayer? = null
    private var activityCounter = 0
    private lateinit var appContext : Context

    fun init(context: Context){
        appContext = context.applicationContext
    }

    fun startThemeSound(musicResId: Int) {
        themeSound = MediaPlayer.create(appContext,(musicResId))
        themeSound?.start()
        themeSound?.isLooping = true
    }
    fun stopThemeSound(){
        themeSound?.pause()
        themeSound?.release()
        themeSound = null
        }

    fun addActivity(musicResId: Int){
        if (activityCounter == 0) {
            startThemeSound(musicResId)
        }
        activityCounter++
    }
    fun stopActivity() {
        activityCounter--
        if (activityCounter == 0) {
            themeSound?.pause()
        }

    }
}