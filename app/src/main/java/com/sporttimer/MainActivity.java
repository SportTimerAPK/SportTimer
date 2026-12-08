package com.sporttimer;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.content.res.AssetFileDescriptor;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import android.content.pm.ActivityInfo;
import android.webkit.JavascriptInterface;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;

public class MainActivity extends Activity {
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        window.setStatusBarColor(Color.rgb(16, 24, 39));
        window.setNavigationBarColor(Color.rgb(16, 24, 39));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(16, 24, 39));
        webView.getSettings().setJavaScriptEnabled(true);
        // Timer sounds are triggered by the timer, not by a fresh user tap.
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setAllowFileAccess(true);
        webView.getSettings().setAllowContentAccess(true);
        webView.getSettings().setSupportZoom(false);
        webView.setOverScrollMode(WebView.OVER_SCROLL_NEVER);
        webView.addJavascriptInterface(new TimerBridge(), "AndroidTimer");
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onJsPrompt(WebView view, String url, String message, String defaultValue, JsPromptResult result) {
                EditText input = new EditText(MainActivity.this);
                input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
                input.setText(defaultValue);
                new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Sport Timer")
                    .setMessage(message)
                    .setView(input)
                    .setPositiveButton("OK", (dialog, which) -> result.confirm(input.getText().toString()))
                    .setNegativeButton("Otkaži", (dialog, which) -> result.cancel())
                    .setOnCancelListener(dialog -> result.cancel())
                    .show();
                return true;
            }
        });
        setContentView(webView);
        webView.loadUrl("file:///android_asset/index.html");
    }

    private class TimerBridge {
        @JavascriptInterface
        public void playBell() {
            runOnUiThread(() -> {
                MediaPlayer player = new MediaPlayer();
                try {
                    AssetFileDescriptor bellFile = getAssets().openFd("boxing_bell.wav");
                    player.setAudioStreamType(AudioManager.STREAM_MUSIC);
                    player.setDataSource(bellFile.getFileDescriptor(), bellFile.getStartOffset(), bellFile.getLength());
                    bellFile.close();
                    player.setOnCompletionListener(MediaPlayer::release);
                    player.setOnErrorListener((mp, what, extra) -> {
                        mp.release();
                        return true;
                    });
                    player.prepare();
                    player.start();
                } catch (Exception error) {
                    player.release();
                }
            });
        }

        @JavascriptInterface
        public void setLandscape(final boolean landscape) {
            runOnUiThread(() -> setRequestedOrientation(landscape
                ? ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
                : ActivityInfo.SCREEN_ORIENTATION_PORTRAIT));
        }

        @JavascriptInterface
        public void setKeepScreenOn(final boolean keepOn) {
            runOnUiThread(() -> {
                if (keepOn) {
                    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                } else {
                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
                }
            });
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.removeJavascriptInterface("AndroidTimer");
            webView.destroy();
        }
        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        super.onDestroy();
    }
}
