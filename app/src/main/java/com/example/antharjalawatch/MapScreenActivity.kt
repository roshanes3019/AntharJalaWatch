package com.example.antharjalawatch

import android.os.Bundle
import android.webkit.WebView
import android.widget.ProgressBar
import android.widget.ImageButton
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.antharjalawatch.viewmodel.HomeViewModel

class MapScreenActivity : AppCompatActivity() {

    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_map_screen)

        val webView: WebView = findViewById(R.id.mapWebView)
        val progress: ProgressBar = findViewById(R.id.mapProgress)
        val btnBack: ImageButton = findViewById(R.id.btnBack)

        btnBack.setOnClickListener { finish() }

        webView.settings.javaScriptEnabled = true
        webView.settings.setSupportZoom(true)
        webView.settings.builtInZoomControls = true
        webView.settings.displayZoomControls = false

        webView.webViewClient = object : android.webkit.WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                progress.visibility = android.view.View.GONE
            }
        }

        viewModel.state.observe(this) { state ->
            val html = buildMapHtml(state.logs)
            webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
        }
    }

    private fun buildMapHtml(logs: List<com.example.antharjalawatch.data.BorewellLog>): String {
        val validLogs = logs.filter { it.latitude != 0.0 && it.longitude != 0.0 }

        val markers = validLogs.joinToString(",\n") { log ->
            val color = when (log.stressLevel()) {
                com.example.antharjalawatch.data.WaterStress.GOOD -> "#4CAF50"
                com.example.antharjalawatch.data.WaterStress.MODERATE -> "#FF9800"
                com.example.antharjalawatch.data.WaterStress.STRESSED -> "#F44336"
                com.example.antharjalawatch.data.WaterStress.CRITICAL -> "#B71C1C"
            }
            """{lat: ${log.latitude}, lng: ${log.longitude}, color: '$color', name: '${log.villageName}', depth: '${log.depthToWater} ft', yield: '${log.yieldInches} in'}"""
        }

        return """
        <!DOCTYPE html>
        <html>
        <head>
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css" />
            <script src="https://unpkg.com/leaflet@1.9.4/dist/leaflet.js"></script>
            <style>
                body { margin: 0; padding: 0; }
                #map { width: 100%; height: 100vh; }
            </style>
        </head>
        <body>
            <div id="map"></div>
            <script>
                var map = L.map('map').setView([17.385, 78.486], 8);
                L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                    attribution: 'OpenStreetMap'
                }).addTo(map);

                var locations = [$markers];
                locations.forEach(function(loc) {
                    var circle = L.circleMarker([loc.lat, loc.lng], {
                        radius: 18,
                        fillColor: loc.color,
                        color: '#fff',
                        weight: 2,
                        fillOpacity: 0.8
                    }).addTo(map);
                    circle.bindPopup(
                        '<b>' + loc.name + '</b><br>' +
                        'Depth: ' + loc.depth + '<br>' +
                        'Yield: ' + loc.yield
                    );
                });
            </script>
        </body>
        </html>
        """.trimIndent()
    }
}
