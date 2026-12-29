package dev.lucy.app

import android.os.Bundle
import android.webkit.WebView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.viewinterop.AndroidView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidView(
                modifier = Modifier.fillMaxSize().background(Color(0xFF3A3550)).safeDrawingPadding(),
                factory = { context ->
                    WebView(context).apply {
 layoutParams = android.view.ViewGroup.LayoutParams(-1, -1)
                        setBackgroundColor(android.graphics.Color.TRANSPARENT)
                        val html = """<html><body style="margin:0;height:100vh;display:flex;justify-content:center;align-items:center">
                            <img src="lucy_base.svg" style="max-width:90%;max-height:90%"></body></html>"""
                        loadDataWithBaseURL("file:///android_asset/lucy/", html, "text/html", "utf-8", null)
                    }
                }
            )
        }
    }
}
