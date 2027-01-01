package com.dnplus.tv

import android.net.Uri
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.dnplus.tv.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        supportActionBar?.hide()

        findViewById<VideoView>(R.id.videoview_4).apply {
            setVideoURI(Uri.parse("https://www.w3schools.com/html/mov_bbb.mp4"))
            setOnPreparedListener { mp ->
                mp.isLooping = true
                start()
            }
        }

        findViewById<WebView>(R.id.webview_5).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webChromeClient = WebChromeClient()
            webViewClient = WebViewClient()
            loadUrl("file:///android_asset/dnplus_tv_app__4_.html")
        }
    }
}
