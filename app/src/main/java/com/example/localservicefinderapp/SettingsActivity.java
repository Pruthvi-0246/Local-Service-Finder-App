package com.example.localservicefinderapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.Toolbar;

import com.google.android.material.switchmaterial.SwitchMaterial;

public class SettingsActivity extends AppCompatActivity {

    private SwitchMaterial switchNotifications, switchDarkMode;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        Toolbar toolbar = findViewById(R.id.toolbarSettings);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);

        switchNotifications = findViewById(R.id.switchNotifications);
        switchDarkMode = findViewById(R.id.switchDarkMode);

        // Load saved states
        switchNotifications.setChecked(prefs.getBoolean("notifications_enabled", true));
        switchDarkMode.setChecked(prefs.getBoolean("dark_mode", false));

        // Notification Toggle
        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("notifications_enabled", isChecked).apply();
            String msg = isChecked ? "Notifications Enabled" : "Notifications Disabled";
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        });

        // Dark Mode Toggle
        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("dark_mode", isChecked).apply();
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
            }
        });

        // WORKING Privacy Policy
        findViewById(R.id.btnPrivacyPolicy).setOnClickListener(v -> {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("TITLE", "Privacy Policy");
            intent.putExtra("URL", "https://www.google.com/policies/privacy/"); // Sample URL
            startActivity(intent);
        });

        // WORKING Help & Support
        findViewById(R.id.btnHelpSupport).setOnClickListener(v -> {
            Intent intent = new Intent(this, WebViewActivity.class);
            intent.putExtra("TITLE", "Help & Support");
            intent.putExtra("URL", "https://support.google.com/"); // Sample URL
            startActivity(intent);
        });

        // About App
        findViewById(R.id.btnAboutApp).setOnClickListener(v -> 
            Toast.makeText(this, "Local Service Finder v1.0\nMade with ❤️ for Users", Toast.LENGTH_LONG).show());
    }
}
