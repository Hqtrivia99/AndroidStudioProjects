package com.example.colormenu;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout mainLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect the LinearLayout
        mainLayout = findViewById(R.id.mainLayout);
    }

    // Create Options Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.color_menu, menu);
        return true;
    }

    // Handle Menu Item Click
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.red) {
            mainLayout.setBackgroundColor(Color.RED);
        } else if (id == R.id.green) {
            mainLayout.setBackgroundColor(Color.GREEN);
        } else if (id == R.id.blue) {
            mainLayout.setBackgroundColor(Color.BLUE);
        } else if (id == R.id.yellow) {
            mainLayout.setBackgroundColor(Color.YELLOW);
        }

        return true;
    }
}