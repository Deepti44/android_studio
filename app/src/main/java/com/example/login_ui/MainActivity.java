package com.example.login_ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // No setContentView — directly start LoginActivity
        startActivity(new Intent(MainActivity.this, LoginActivity.class));
        finish(); // Close MainActivity so user can't return to it
    }
}
