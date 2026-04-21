package com.example.localservicefinderapp;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST_CODE = 1001;
    private FusedLocationProviderClient fusedLocationClient;
    private TextView tvLocation, tvGreeting;
    private EditText etServiceType;
    private ImageButton btnFindProviders;
    private View btnLogout, btnAddProvider, btnGeminiChat;
    private BottomNavigationView bottomNavigation;
    private ImageView ivPromoBg;
    private double latitude = 18.5204, longitude = 73.8567; // Pune

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTheme(R.style.Theme_LocalServiceFinderApp);
        setContentView(R.layout.activity_main);

        // Initialize Views
        tvLocation = findViewById(R.id.tvLocation);
        tvGreeting = findViewById(R.id.tvGreeting);
        etServiceType = findViewById(R.id.etServiceType);
        btnFindProviders = findViewById(R.id.btnFindProviders);
        btnLogout = findViewById(R.id.btnLogout);
        btnAddProvider = findViewById(R.id.btnAddProvider);
        btnGeminiChat = findViewById(R.id.btnGeminiChat);
        ivPromoBg = findViewById(R.id.ivPromoBg);
        bottomNavigation = findViewById(R.id.bottom_navigation);

        // Professional Image Loading for Promo
        Glide.with(this)
            .load("https://images.unsplash.com/photo-1628177142898-93e36e4e3a50?q=80&w=1000") // Professional Deep Cleaning
            .transform(new CenterCrop())
            .into(ivPromoBg);

        // Set Real User Name
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        String name = prefs.getString("user_name", "User");
        tvGreeting.setText("Good Morning, " + name + " 👋");

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        checkLocationPermission();

        // VIEW ALL CLICK
        findViewById(R.id.tvViewAll).setOnClickListener(v -> searchService("All"));

        // CATEGORY CLICKS
        findViewById(R.id.btnACRepair).setOnClickListener(v -> searchService("AC Repair"));
        findViewById(R.id.btnCleaning).setOnClickListener(v -> searchService("Cleaning"));
        findViewById(R.id.btnElectrician).setOnClickListener(v -> searchService("Electrician"));
        findViewById(R.id.btnPlumber).setOnClickListener(v -> searchService("Plumber"));
        findViewById(R.id.btnPestControl).setOnClickListener(v -> searchService("Pest Control"));
        findViewById(R.id.btnAppliances).setOnClickListener(v -> searchService("Appliance"));

        // PROMO CLICKS
        findViewById(R.id.btnBookNowPromo).setOnClickListener(v -> searchService("Cleaning"));
        findViewById(R.id.btnPromoBook).setOnClickListener(v -> searchService("Cleaning"));

        // SEARCH LOGIC
        btnFindProviders.setOnClickListener(v -> searchService(etServiceType.getText().toString().trim()));

        // AI & PROFILE
        btnGeminiChat.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ChatActivity.class)));
        btnAddProvider.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AddProviderActivity.class)));

        btnLogout.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        });

        // BOTTOM NAV
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_bookings) {
                startActivity(new Intent(MainActivity.this, MyBookingsActivity.class));
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(MainActivity.this, ProfileActivity.class));
                return true;
            } else if (id == R.id.nav_settings) {
                startActivity(new Intent(MainActivity.this, SettingsActivity.class));
                return true;
            } else if (id == R.id.nav_home) {
                // Already on Home, maybe scroll to top
                return true;
            }
            return false;
        });
    }

    private void searchService(String serviceType) {
        if (serviceType.isEmpty()) {
            Toast.makeText(MainActivity.this, "What are you looking for?", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent intent = new Intent(MainActivity.this, ProviderListActivity.class);
        intent.putExtra("LATITUDE", latitude);
        intent.putExtra("LONGITUDE", longitude);
        intent.putExtra("SERVICE_TYPE", serviceType);
        startActivity(intent);
    }

    private void checkLocationPermission() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, LOCATION_PERMISSION_REQUEST_CODE);
        } else {
            getLastLocation();
        }
    }

    private void getLastLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.getLastLocation().addOnSuccessListener(this, location -> {
                tvLocation.setText("📍 Pune, Maharashtra");
                if (location != null) {
                    latitude = location.getLatitude();
                    longitude = location.getLongitude();
                }
            });
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE && grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            getLastLocation();
        }
    }
}
