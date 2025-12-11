package com.example.myapplication3

import android.content.Intent
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.FrameLayout
import android.widget.ImageView

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val splashImage = findViewById<ImageView>(R.id.splashImage)
        val rootLayout = findViewById<FrameLayout>(R.id.splashRoot)

        // 1. SPLASH (3 saniye)
        Handler(Looper.getMainLooper()).postDelayed({

            // 2. SPLASH BAŞLA
            splashImage.setImageResource(R.drawable.taht)
            rootLayout.setBackgroundColor(Color.BLACK)

            // TAM EKRAN YAP
            val params = splashImage.layoutParams
            params.width = FrameLayout.LayoutParams.MATCH_PARENT
            params.height = FrameLayout.LayoutParams.MATCH_PARENT
            splashImage.layoutParams = params

            splashImage.scaleType = ImageView.ScaleType.CENTER_CROP

            // 3 saniye sonra ana sayfa
            Handler(Looper.getMainLooper()).postDelayed({
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }, 3000)

        }, 3000)
    }
}
