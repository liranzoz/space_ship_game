package com.example.space_ship_game

import android.content.Context
import android.media.MediaPlayer

object MusicManager {

    private lateinit var themeSound: MediaPlayer
    private var activityCounter = 0
    private lateinit var appContext : Context

    fun init(context: Context){
        appContext = context.applicationContext
        activityCounter++
    }

    fun startThemeSound(musicResId: Int) {
        themeSound = MediaPlayer.create(appContext,(musicResId))
        themeSound.start()
        themeSound.isLooping = true

//        if (mediaPlayer == null) {
//            mediaPlayer = MediaPlayer.create(context, musicResId)
//            mediaPlayer?.isLooping = true
//            mediaPlayer?.start()
//        } else {
//            if (mediaPlayer?.isPlaying == false) {
//                mediaPlayer?.start()
//            }
//        }
    }
    fun stopThemeSound(){
        if (themeSound.isPlaying) {
            themeSound.pause()
        }
    }

    fun onActivityStop() {
        activityCounter--
        if (activityCounter == 0) {
            themeSound.pause()
        }
        themeSound.release()
    }
}