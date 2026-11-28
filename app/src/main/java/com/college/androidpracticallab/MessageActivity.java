package com.college.androidpracticallab;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

/** Destination Activity used to demonstrate explicit Intent extras. */
public class MessageActivity extends Activity {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        TextView view=new TextView(this);
        view.setTextSize(22);
        view.setPadding(24,24,24,24);
        view.setText("Message received through explicit Intent:\n\n" +
            getIntent().getStringExtra("message"));
        setContentView(view);
    }
}
