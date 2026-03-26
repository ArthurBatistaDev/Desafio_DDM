package com.unisanta.desafioindiano

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class WebActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_web)


        val webView = findViewById<WebView>(R.id.webView)

        webView.webViewClient = object : WebViewClient() {}

        val url = intent.getStringExtra("url")

        if (url != null && url.isNotEmpty()) {

            var urlFinal = url

            if (!url.startsWith("http://") && !url.startsWith("https://")) {
                urlFinal = "https://$url"
            }

            webView.loadUrl(urlFinal)
        }
    }
}