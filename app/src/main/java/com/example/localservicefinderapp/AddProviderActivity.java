package com.example.localservicefinderapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AddProviderActivity extends AppCompatActivity {

    private EditText etName, etPhone, etService, etPrice;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_provider);

        etName = findViewById(R.id.etProviderName);
        etPhone = findViewById(R.id.etProviderPhone);
        etService = findViewById(R.id.etProviderService);
        etPrice = findViewById(R.id.etProviderPrice);
        btnSubmit = findViewById(R.id.btnSubmitProvider);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String service = etService.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty() || service.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int price = Integer.parseInt(priceStr);
            
            // Save locally for demo (SharedPreferences)
            saveProviderLocally(name, service, price);

            Toast.makeText(this, "Provider Registered Successfully!", Toast.LENGTH_LONG).show();
            finish();
        });
    }

    private void saveProviderLocally(String name, String service, int price) {
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        Gson gson = new Gson();
        
        // Load existing
        String json = prefs.getString("custom_providers", "[]");
        Type type = new TypeToken<ArrayList<Provider>>() {}.getType();
        ArrayList<Provider> customList = gson.fromJson(json, type);
        
        // Add new (Using Pune coordinates for demo)
        Provider newProvider = new Provider(
            UUID.randomUUID().toString(),
            name,
            service,
            5.0, // New provider default rating
            18.5204, 
            73.8567,
            price,
            "Newly Joined"
        );
        customList.add(newProvider);
        
        // Save back
        String newJson = gson.toJson(customList);
        prefs.edit().putString("custom_providers", newJson).apply();
    }
}
