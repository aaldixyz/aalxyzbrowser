package com.aalxyzbroswer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(15, 17, 23);
    private final int PANEL = Color.rgb(28, 31, 41);
    private final int TEXT = Color.WHITE;
    private LinearLayout root, profileList;
    private WebView webView;
    private EditText address;
    private final ArrayList<String> profiles = new ArrayList<>();
    private int activeProfile = 0;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        for (int i = 1; i <= 10; i++) profiles.add("Profile " + i);
        showDashboard();
    }

    private TextView text(String value, int size) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextColor(TEXT); t.setTextSize(size);
        t.setPadding(18, 14, 18, 14);
        return t;
    }

    private Button button(String label) {
        Button b = new Button(this);
        b.setText(label); b.setTextColor(TEXT);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(PANEL));
        return b;
    }

    private void base(String title) {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        setContentView(root);
        root.addView(text(title, 23));
    }

    private void showDashboard() {
        base("aalxyzbroswer");
        root.addView(text("YOUR BROWSER. YOUR CONTROL.", 11));
        root.addView(text("Pilih salah satu dari 10 profil", 15));
        ScrollView scroll = new ScrollView(this);
        profileList = new LinearLayout(this);
        profileList.setOrientation(LinearLayout.VERTICAL);
        for (int i = 0; i < profiles.size(); i++) {
            final int index = i;
            Button b = button(profiles.get(i) + (i == activeProfile ? "  • ACTIVE" : ""));
            b.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
            b.setOnClickListener(v -> {
                activeProfile = index;
                showBrowser();
            });
            profileList.addView(b, new LinearLayout.LayoutParams(-1, -2));
        }
        scroll.addView(profileList);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        root.addView(text("Versi awal • Profil tersimpan lokal", 12));
    }

    private void showBrowser() {
        base(profiles.get(activeProfile));
        LinearLayout bar = new LinearLayout(this);
        address = new EditText(this);
        address.setSingleLine(true);
        address.setTextColor(TEXT);
        address.setHintTextColor(Color.LTGRAY);
        address.setHint("Masukkan URL atau kata pencarian");
        address.setImeOptions(EditorInfo.IME_ACTION_GO);
        address.setText("https://example.com");
        bar.addView(address, new LinearLayout.LayoutParams(0, -2, 1));
        Button go = button("GO");
        bar.addView(go);
        root.addView(bar);
        go.setOnClickListener(v -> navigate());
        address.setOnEditorActionListener((v, action, event) -> {
            if (action == EditorInfo.IME_ACTION_GO) { navigate(); return true; }
            return false;
        });
        Button back = button("← Kembali ke profil");
        back.setOnClickListener(v -> showDashboard());
        root.addView(back);
        webView = new WebView(this);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());
        root.addView(webView, new LinearLayout.LayoutParams(-1, 0, 1));
        webView.loadUrl("https://example.com");
    }

    private void navigate() {
        String url = address.getText().toString().trim();
        if (url.isEmpty()) return;
        if (!url.contains("://")) {
            if (url.contains(".") && !url.contains(" ")) url = "https://" + url;
            else url = "https://www.google.com/search?q=" + android.net.Uri.encode(url);
        }
        webView.loadUrl(url);
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else showDashboard();
    }

    @Override protected void onDestroy() {
        if (webView != null) { webView.destroy(); webView = null; }
        super.onDestroy();
    }
}
