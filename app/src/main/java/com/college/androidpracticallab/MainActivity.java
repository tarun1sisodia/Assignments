package com.college.androidpracticallab;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView list = findViewById(R.id.practical_list);
        String[] titles = getResources().getStringArray(R.array.practical_titles);
        list.setAdapter(new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, titles));

        list.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, PracticalActivity.class);
            intent.putExtra(PracticalActivity.EXTRA_NUMBER, position + 1);
            startActivity(intent);
        });
    }
}
