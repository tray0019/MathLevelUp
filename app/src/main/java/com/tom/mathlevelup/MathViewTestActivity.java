package com.tom.mathlevelup;

import android.os.Bundle;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceError;


public class MathViewTestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_math_view_test); // or your correct XML

        WebView webView = findViewById(R.id.mathWebView);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);

        // ✅ Add the WebViewClient HERE
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                Log.d("WEBVIEW", "Page loaded.");
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                Log.e("WEBVIEW", "Load error: " + error.getDescription());
            }
        });

        String html = "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "  <meta charset='utf-8'>\n" +
                "  <link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/katex@0.16.2/dist/katex.min.css'>\n" +
                "  <script defer src='https://cdn.jsdelivr.net/npm/katex@0.16.2/dist/katex.min.js'></script>\n" +
                "</head>\n" +
                "<body>\n" +
                "  <div id='math'></div>\n" +
                "  <script>\n" +
                "    document.addEventListener('DOMContentLoaded', function() {\n" +
                "      katex.render(\"\\\\frac{1}{2} + \\\\frac{1}{4} = \\\\frac{3}{4}\", document.getElementById('math'));\n" +
                "    });\n" +
                "  </script>\n" +
                "</body>\n" +
                "</html>";

        webView.loadDataWithBaseURL(null, html, "text/html", "utf-8", null);
    }



}
