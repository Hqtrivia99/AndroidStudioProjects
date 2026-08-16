package com.example.p2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        String username = getIntent().getStringExtra("USERNAME");
        TextView welcomeText = findViewById(R.id.welcometext);
        if (welcomeText != null && username != null) {
            welcomeText.setText(getString(R.string.welcome_message, username));
        }
    }
}
