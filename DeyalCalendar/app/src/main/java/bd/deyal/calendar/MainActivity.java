package bd.deyal.calendar;

import android.app.Activity;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private WebView web;

    private class Bridge {
        @JavascriptInterface
        public void setReminders(String json) {
            Scheduler.apply(getApplicationContext(), json);
        }

        @JavascriptInterface
        public void test() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    askNotificationPermission();
                    try {
                        Scheduler.notifyNow(getApplicationContext(), 9999, "স্মরণ পরীক্ষা", "নোটিফিকেশন ঠিকভাবে আসছে।");
                    } catch (Exception e) {
                        // কিছু না করে চুপ থাকা
                    }
                }
            });
        }
    }

    private void askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33
                && checkSelfPermission("android.permission.POST_NOTIFICATIONS") != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[] {"android.permission.POST_NOTIFICATIONS"}, 1);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(0xFFB3261E);
        Scheduler.ensureChannel(getApplicationContext());
        askNotificationPermission();
        web = new WebView(this);
        web.setBackgroundColor(Color.parseColor("#FDECCB"));
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setTextZoom(100);
        s.setSupportZoom(false);
        s.setBuiltInZoomControls(false);
        web.addJavascriptInterface(new Bridge(), "AndroidCal");
        web.setWebViewClient(new WebViewClient());
        setContentView(web);
        if (savedInstanceState == null) {
            web.loadUrl("file:///android_asset/index.html");
        } else {
            web.restoreState(savedInstanceState);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        web.saveState(outState);
    }
}
