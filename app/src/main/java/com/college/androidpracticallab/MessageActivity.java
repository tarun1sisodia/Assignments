package com.college.androidpracticallab;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MessageActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_message);
        TextView message = findViewById(R.id.received_message);
        message.setText(getIntent().getStringExtra("message"));
    }
}
