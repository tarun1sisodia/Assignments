package com.college.androidpracticallab;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Practical 3: demonstrates real Activity lifecycle callbacks. */
public class Practical3LifecycleActivity extends Activity {
    private static final String TAG = "Practical3Lifecycle";
    private TextView events;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        events = new TextView(this);
        events.setTextColor(Color.DKGRAY);
        events.setTextSize(18);
        events.setPadding(24,24,24,24);
        events.setText("onCreate()");
        setContentView(events);
        record("onCreate");
    }
    private void record(String event) {
        Log.d(TAG,event);
        if (events != null) events.append("\n" + event + "()");
    }
    @Override protected void onStart() { super.onStart(); record("onStart"); }
    @Override protected void onResume() { super.onResume(); record("onResume"); }
    @Override protected void onPause() { record("onPause"); super.onPause(); }
    @Override protected void onStop() { record("onStop"); super.onStop(); }
    @Override protected void onRestart() { super.onRestart(); record("onRestart"); }
    @Override protected void onDestroy() { record("onDestroy"); super.onDestroy(); }
}
