package com.example.p1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Load activity_main.xml
        setContentView(R.layout.activity_main);

        // Set background colors for TextViews
        setBackgroundColor(R.id.name, Color.RED);
        setBackgroundColor(R.id.qualification, Color.GREEN);
        setBackgroundColor(R.id.contact, Color.BLUE);
        setBackgroundColor(R.id.email, Color.YELLOW);
        setBackgroundColor(R.id.address, Color.MAGENTA);
    }

    private void setBackgroundColor(int id, int color) {
        View view = findViewById(id);
        if (view != null) {
            view.setBackgroundColor(color);
        }
    }
}