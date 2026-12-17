
package com.sportscar.studio

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(7, 11, 18)
        window.navigationBarColor = Color.rgb(7, 11, 18)

        WebView.setWebContentsDebuggingEnabled(true)

        val view = WebView(this)

        view.setLayerType(View.LAYER_TYPE_HARDWARE, null)

        view.settings.javaScriptEnabled = true
        view.settings.domStorageEnabled = true
        view.settings.allowFileAccess = true
        view.settings.allowContentAccess = true
        view.settings.cacheMode = android.webkit.WebSettings.LOAD_DEFAULT

        view.webChromeClient = WebChromeClient()
        view.webViewClient = WebViewClient()

        view.setBackgroundColor(Color.rgb(7, 11, 18))

        setContentView(view)

        view.loadUrl("file:///android_asset/index.html")
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        super.onBackPressed()
    }
}
