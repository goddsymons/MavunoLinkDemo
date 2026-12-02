package com.example.mavunolinkdemo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mavunolinkdemo.activities.VisitActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button openVisitButton = findViewById(R.id.openVisitButton);

        openVisitButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, VisitActivity.class);
            startActivity(intent);
        });
    }
}