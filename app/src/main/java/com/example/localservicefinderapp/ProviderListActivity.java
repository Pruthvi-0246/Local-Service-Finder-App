package com.example.localservicefinderapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProviderListActivity extends AppCompatActivity {

    private RecyclerView rvProviders;
    private ProviderAdapter adapter;
    private List<Provider> providerList = new ArrayList<>();
    private String serviceType;
    private double userLat, userLong;
    private LinearLayout emptyState;
    private Button btnAddProviderEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider_list);

        userLat = getIntent().getDoubleExtra("LATITUDE", 0);
        userLong = getIntent().getDoubleExtra("LONGITUDE", 0);
        serviceType = getIntent().getStringExtra("SERVICE_TYPE");

        TextView tvHeader = findViewById(R.id.tvHeader);
        tvHeader.setText("Available " + serviceType + "s");

        rvProviders = findViewById(R.id.rvProviders);
        emptyState = findViewById(R.id.emptyState);
        btnAddProviderEmpty = findViewById(R.id.btnAddProviderEmpty);
        
        rvProviders.setLayoutManager(new LinearLayoutManager(this));

        btnAddProviderEmpty.setOnClickListener(v -> {
            startActivity(new Intent(ProviderListActivity.this, AddProviderActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        fetchProviders(); 
    }

    private void fetchProviders() {
        List<Provider> allProviders = new ArrayList<>();
        
        // --- EXPANDED MOCK DATA FOR ALL CATEGORIES ---
        
        // Plumbers
        allProviders.add(new Provider("P1", "Rohit Kumar", "Plumber", 4.8, 18.5204, 73.8567, 250, "5+ years"));
        allProviders.add(new Provider("P2", "Rahul Sharma", "Plumber", 4.5, 18.5300, 73.8600, 300, "3+ years"));
        allProviders.add(new Provider("P3", "Vikram Singh", "Plumber", 4.2, 18.5150, 73.8500, 200, "8+ years"));
        allProviders.add(new Provider("P4", "Sanjay Mistri", "Plumber", 4.6, 18.5250, 73.8450, 280, "10 years"));
        allProviders.add(new Provider("P5", "Arjun Plumbing", "Plumber", 4.9, 18.5400, 73.8700, 350, "6 years"));
        
        // Electricians
        allProviders.add(new Provider("E1", "Suresh Electrician", "Electrician", 4.5, 18.5100, 73.8400, 350, "10+ years"));
        allProviders.add(new Provider("E2", "Mohit Power Solutions", "Electrician", 4.9, 18.5400, 73.8700, 400, "4+ years"));
        allProviders.add(new Provider("E3", "Anil Electric Works", "Electrician", 4.3, 18.5250, 73.8550, 300, "6 years"));
        allProviders.add(new Provider("E4", "Rajeev Wireman", "Electrician", 4.7, 18.5350, 73.8650, 380, "12 years"));
        allProviders.add(new Provider("E5", "Power Guru Services", "Electrician", 4.4, 18.5150, 73.8450, 320, "3 years"));

        // AC Repair
        allProviders.add(new Provider("AC1", "Cool Air Services", "AC Repair", 4.7, 18.5350, 73.8650, 500, "7 years"));
        allProviders.add(new Provider("AC2", "Perfect Cooling", "AC Repair", 4.6, 18.5050, 73.8450, 450, "5 years"));
        allProviders.add(new Provider("AC3", "Ice-berg AC Experts", "AC Repair", 4.8, 18.5220, 73.8580, 550, "10+ years"));
        allProviders.add(new Provider("AC4", "Arctic AC Care", "AC Repair", 4.5, 18.5450, 73.8750, 480, "4 years"));
        allProviders.add(new Provider("AC5", "Chill Master Pune", "AC Repair", 4.9, 18.5120, 73.8420, 600, "15 years"));

        // Cleaning
        allProviders.add(new Provider("C1", "Sparkle Cleaners", "Cleaning", 4.9, 18.5200, 73.8500, 500, "6 years"));
        allProviders.add(new Provider("C2", "Pune Home Services", "Cleaning", 4.7, 18.5300, 73.8600, 450, "4 years"));
        allProviders.add(new Provider("C3", "Quick Clean Squad", "Cleaning", 4.6, 18.5000, 73.8400, 400, "2 years"));
        allProviders.add(new Provider("C4", "Cleanify Pune", "Cleaning", 4.8, 18.5420, 73.8720, 550, "8 years"));
        allProviders.add(new Provider("C5", "Dust Busters", "Cleaning", 4.5, 18.5180, 73.8480, 420, "5 years"));

        // Pest Control
        allProviders.add(new Provider("PC1", "Bug Busters", "Pest Control", 4.8, 18.5180, 73.8520, 800, "9 years"));
        allProviders.add(new Provider("PC2", "Safe Home Pest Control", "Pest Control", 4.5, 18.5280, 73.8620, 700, "4 years"));
        allProviders.add(new Provider("PC3", "Pest Terminator", "Pest Control", 4.7, 18.5380, 73.8720, 900, "12 years"));

        // Appliance Repair
        allProviders.add(new Provider("AP1", "Appliance Care", "Appliance", 4.6, 18.5120, 73.8420, 350, "8 years"));
        allProviders.add(new Provider("AP2", "Gadget Fixers", "Appliance", 4.4, 18.5320, 73.8620, 300, "3 years"));
        allProviders.add(new Provider("AP3", "Smart Tech Repair", "Appliance", 4.8, 18.5220, 73.8520, 400, "10 years"));

        // Carpenters
        allProviders.add(new Provider("CP1", "Woodwork Masters", "Carpenter", 4.7, 18.5100, 73.8400, 600, "12+ years"));
        allProviders.add(new Provider("CP2", "Furniture Fix", "Carpenter", 4.3, 18.5400, 73.8700, 500, "5 years"));
        allProviders.add(new Provider("CP3", "Modern Carpentry", "Carpenter", 4.5, 18.5250, 73.8550, 550, "8 years"));

        // Painters
        allProviders.add(new Provider("PN1", "Rainbow Painters", "Painter", 4.6, 18.5200, 73.8500, 1000, "15 years"));
        allProviders.add(new Provider("PN2", "Wall Art Decor", "Painter", 4.8, 18.5300, 73.8600, 1200, "10 years"));

        // 2. LOAD CUSTOM PROVIDERS FROM STORAGE
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        String json = prefs.getString("custom_providers", "[]");
        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Provider>>() {}.getType();
        ArrayList<Provider> customList = gson.fromJson(json, type);
        
        if (customList != null) {
            allProviders.addAll(customList);
        }

        providerList.clear();
        for (Provider p : allProviders) {
            // Flexible matching for categories
            if (p.getServiceType().equalsIgnoreCase(serviceType) || 
                serviceType.equalsIgnoreCase("All") ||
                p.getServiceType().toLowerCase().contains(serviceType.toLowerCase()) ||
                (serviceType.equalsIgnoreCase("Appliances") && p.getServiceType().equalsIgnoreCase("Appliance"))) {
                
                double dist = calculateDistance(userLat, userLong, p.getLatitude(), p.getLongitude());
                p.setDistance(dist);
                providerList.add(p);
            }
        }

        Collections.sort(providerList, (p1, p2) -> Double.compare(p2.getRating(), p1.getRating()));

        adapter = new ProviderAdapter(providerList, provider -> {
            Intent intent = new Intent(ProviderListActivity.this, BookingActivity.class);
            intent.putExtra("PROVIDER", provider);
            startActivity(intent);
        });
        rvProviders.setAdapter(adapter);

        if (providerList.isEmpty()) {
            rvProviders.setVisibility(View.GONE);
            emptyState.setVisibility(View.VISIBLE);
        } else {
            rvProviders.setVisibility(View.VISIBLE);
            emptyState.setVisibility(View.GONE);
        }
    }

    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        float[] results = new float[1];
        android.location.Location.distanceBetween(lat1, lon1, lat2, lon2, results);
        return results[0] / 1000.0; // Convert to km
    }
}
