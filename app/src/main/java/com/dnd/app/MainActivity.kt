package com.dnd.app

import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var webView: WebView
    private lateinit var bottomNavigation: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webView)
        bottomNavigation = findViewById(R.id.bottomNavigation)

        // Настройка встроенного браузера
        webView.webViewClient = WebViewClient() 
        webView.webChromeClient = WebChromeClient()
        val webSettings: WebSettings = webView.settings
        webSettings.javaScriptEnabled = true
        webSettings.domStorageEnabled = true

        // При первом запуске открываем dnd.su
        if (savedInstanceState == null) {
            webView.loadUrl("https://dnd.su/")
        }

        // Логика переключения по кнопкам меню
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_classic -> {
                    webView.loadUrl("https://dnd.su/")
                    true
                }
                R.id.nav_next -> {
                    webView.loadUrl("https://next.dnd.su/")
                    true
                }
                else -> false
            }
        }
    }

    // Обработка кнопки "Назад" (на телефоне), чтобы возвращаться на предыдущую страницу сайта
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
