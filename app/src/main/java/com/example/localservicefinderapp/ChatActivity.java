package com.example.localservicefinderapp;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

    private RecyclerView rvChat;
    private EditText etMessage;
    private ImageButton btnSendMessage;
    private LinearLayout emptyState;
    private ChatAdapter adapter;
    private List<ChatMessage> messageList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Header Setup
        Toolbar toolbar = findViewById(R.id.toolbarChat);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        // Initialize Views
        rvChat = findViewById(R.id.rvChat);
        etMessage = findViewById(R.id.etMessage);
        btnSendMessage = findViewById(R.id.btnSendMessage);
        emptyState = findViewById(R.id.emptyState);

        // Setup RecyclerView
        adapter = new ChatAdapter(messageList);
        rvChat.setLayoutManager(new LinearLayoutManager(this));
        rvChat.setAdapter(adapter);

        // Send Button Logic
        btnSendMessage.setOnClickListener(v -> sendMessage(etMessage.getText().toString().trim()));

        // Suggestion Chips Logic
        findViewById(R.id.chipPlumber).setOnClickListener(v -> sendMessage(((Chip)v).getText().toString()));
        findViewById(R.id.chipElectrician).setOnClickListener(v -> sendMessage(((Chip)v).getText().toString()));
        findViewById(R.id.chipCharges).setOnClickListener(v -> sendMessage(((Chip)v).getText().toString()));
    }

    private void sendMessage(String text) {
        if (text.isEmpty()) return;

        // Hide empty state on first message
        if (messageList.isEmpty()) {
            emptyState.setVisibility(View.GONE);
            rvChat.setVisibility(View.VISIBLE);
        }

        // Add User Message
        messageList.add(new ChatMessage(text, true));
        adapter.notifyItemInserted(messageList.size() - 1);
        rvChat.scrollToPosition(messageList.size() - 1);
        etMessage.setText("");

        // Simulate AI Response
        simulateAiResponse(text);
    }

    private void simulateAiResponse(String userQuery) {
        new Handler().postDelayed(() -> {
            String response;
            if (userQuery.toLowerCase().contains("plumber")) {
                response = "I found 3 plumbers near Pune: Rohit Kumar (₹250), Rahul Sharma (₹300), and Vikram Singh (₹200). Who would you like to book?";
            } else if (userQuery.toLowerCase().contains("electrician")) {
                response = "Electricians available: Suresh (₹350) and Mohit (₹400). Both have great ratings!";
            } else if (userQuery.toLowerCase().contains("cost") || userQuery.toLowerCase().contains("charge")) {
                response = "Standard visiting charges are between ₹150 to ₹500 depending on the service type.";
            } else {
                response = "I'm your Local Service Assistant. I can help you find plumbers, electricians, carpenters, and more. Try asking 'Find a plumber'.";
            }

            messageList.add(new ChatMessage(response, false));
            adapter.notifyItemInserted(messageList.size() - 1);
            rvChat.scrollToPosition(messageList.size() - 1);
        }, 1500); // 1.5 second delay for realistic feel
    }
}
