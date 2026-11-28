package com.college.androidpracticallab;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Home screen: opens one of the fourteen practical demonstrations. */
public class MainActivity extends Activity {
    private static final String[] TITLES = {
        "GUI Components, Fonts & Colors", "Layout Managers & Event Listeners",
        "Activity Lifecycle", "Explicit Intents", "Basic Calculator",
        "Fragment Lifecycle", "Implicit Intents", "Broadcast Sender & Receiver",
        "Service Lifecycle", "Graphical Primitives", "SQLite Database",
        "Accelerometer Sensor", "Multithreading", "GPS Location"
    };

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(23,59,131));
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(20), dp(20), dp(20), dp(20));
        page.setBackgroundColor(Color.rgb(246,248,252));

        TextView heading = new TextView(this);
        heading.setText("Android Practical Lab");
        heading.setTextSize(27);
        heading.setTextColor(Color.rgb(22,39,68));
        heading.setTypeface(null, 1);
        page.addView(heading);

        TextView sub = new TextView(this);
        sub.setText("14 Android development experiments • Java + XML concepts");
        sub.setTextSize(14);
        sub.setTextColor(Color.DKGRAY);
        sub.setPadding(0, dp(6), 0, dp(18));
        page.addView(sub);

        ScrollView scroll = new ScrollView(this);
        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        for (int i = 0; i < TITLES.length; i++) {
            final int number = i + 1;
            Button item = new Button(this);
            item.setAllCaps(false);
            item.setGravity(Gravity.CENTER_VERTICAL);
            item.setText(String.format("%02d   %s", number, TITLES[i]));
            item.setTextSize(15);
            item.setOnClickListener(v -> {
                Intent intent = new Intent(this, PracticalActivity.class);
                intent.putExtra(PracticalActivity.EXTRA_NUMBER, number);
                startActivity(intent);
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(62));
            lp.bottomMargin = dp(8);
            list.addView(item, lp);
        }
        scroll.addView(list);
        page.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(page);
    }

    private int dp(int value) {
        return (int)(value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
