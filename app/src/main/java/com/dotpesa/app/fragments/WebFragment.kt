package com.dotpesa.app.fragments
import android.content.Context
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment
import com.dotpesa.app.R
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions
import androidx.activity.result.contract.ActivityResultContracts
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

class WebFragment : Fragment() {
    private lateinit var web: WebView
    private val qrLauncher = registerForActivityResult(ScanContract()) { result ->
        if (result.contents != null) {
            val url = result.contents
            val prefs = requireActivity().getSharedPreferences("app_settings", Context.MODE_PRIVATE)
            prefs.edit().putString("server_url", url).apply()
            setupWebView(url)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val v = inflater.inflate(R.layout.fragment_web, container, false)
        web = v.findViewById(R.id.webView)
        val prefs = requireActivity().getSharedPreferences("app_settings", Context.MODE_PRIVATE)
        val url = prefs.getString("server_url", "") ?: ""
        setupWebView(if (url.isBlank()) "about:blank" else url)
        return v
    }
    fun reloadWebView() { web.reload() }
    fun startQrScanner() { val options = ScanOptions(); options.setDesiredBarcodeFormats(ScanOptions.QR_CODE); options.setPrompt("Scan server URL QR"); options.setBeepEnabled(true); qrLauncher.launch(options) }
    private fun setupWebView(url: String) { web.webViewClient = WebViewClient(); web.settings.javaScriptEnabled = true; if (url.isNotBlank()) web.loadUrl(url) else web.loadData("<html><body><h3>No URL set in Settings</h3></body></html>", "text/html", "utf-8") }
}
