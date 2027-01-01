package com.dnplus.tv

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.VideoView
import androidx.appcompat.app.AppCompatActivity
import com.dnplus.tv.R

class MainActivity : AppCompatActivity() {

    private lateinit var videoView: VideoView
    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        videoView = findViewById<VideoView>(R.id.videoview_4)
        webView = findViewById<WebView>(R.id.webview_5)

        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            mediaPlaybackRequiresUserGesture = false
            mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
        }
        webView.webChromeClient = WebChromeClient()
        webView.webViewClient = WebViewClient()
        webView.addJavascriptInterface(NativeBridge(), "AndroidVideoView")

        webView.loadUrl("file:///android_asset/dnplus_tv_app__4_.html")
    }

    inner class NativeBridge {
        @JavascriptInterface
        fun playVideo(url: String, title: String, category: String, format: String) {
            runOnUiThread {
                if (url.isBlank()) return@runOnUiThread
                videoView.setVideoURI(Uri.parse(url))
                videoView.start()
            }
        }

        @JavascriptInterface
        fun stopVideo() {
            runOnUiThread {
                videoView.stopPlayback()
            }
        }
    }
}

