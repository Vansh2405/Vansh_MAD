
package com.example.lab119to22;

import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText editURL;
    Button loadView;
    WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editURL = findViewById(R.id.enter);
        loadView = findViewById(R.id.btnLoadUrl);
        webView = findViewById(R.id.webview);

        // Open website inside WebView
        webView.setWebViewClient(new WebViewClient());

        // Button click event
        loadView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String URL = editURL.getText().toString().trim();

                // Add https:// if missing
                if (!URL.startsWith("http://") &&
                        !URL.startsWith("https://")) {
                    URL = "https://" + URL;
                }

                webView.loadUrl(URL);
            }
        });

        // Window Insets
        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                });
    }
}
