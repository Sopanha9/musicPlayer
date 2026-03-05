package com.example.musicui

import android.media.MediaPlayer
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var mediaPlayer: MediaPlayer? = null
    private lateinit var btnPlayMusic: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        btnPlayMusic = findViewById(R.id.btnPlayMusic)
        btnPlayMusic.setOnClickListener {
            togglePlayback()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun togglePlayback() {
        val player = mediaPlayer ?: createMediaPlayer().also { mediaPlayer = it }

        if (player == null) {
            Toast.makeText(this, getString(R.string.no_audio_source), Toast.LENGTH_SHORT).show()
            return
        }

        if (player.isPlaying) {
            player.pause()
            btnPlayMusic.text = getString(R.string.play_music)
        } else {
            player.start()
            btnPlayMusic.text = getString(R.string.pause_music)
        }
    }

    private fun createMediaPlayer(): MediaPlayer? {
        val player = MediaPlayer.create(this, R.raw.believer)
        if (player != null) {
            player.setOnCompletionListener {
                btnPlayMusic.text = getString(R.string.play_music)
            }
        }
        return player
    }

    override fun onDestroy() {
        mediaPlayer?.release()
        mediaPlayer = null
        super.onDestroy()
    }
}