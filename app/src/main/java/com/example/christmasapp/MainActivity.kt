package com.example.christmasapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.ui.PlayerView
import com.google.android.exoplayer2.MediaItem

class MainActivity : AppCompatActivity() {
    private lateinit var player: ExoPlayer
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val playerView = findViewById<PlayerView>(R.id.videoBackground)

        player = ExoPlayer.Builder(this).build()
        playerView.player = player

        var loginBtn = findViewById<Button>(R.id.loginBtn)
        val videoUri = Uri.parse("android.resource://${packageName}/${R.raw.christmass}")
        val mediaItem = MediaItem.fromUri(videoUri)

        player.setMediaItem(mediaItem)
        player.repeatMode = ExoPlayer.REPEAT_MODE_ALL
        player.volume = 0f  // mute background video
        player.prepare()
        player.play()

        loginBtn.setOnClickListener {
            val intent = Intent(this, Second_Class::class.java)
            startActivity(intent)
        }

    }

}