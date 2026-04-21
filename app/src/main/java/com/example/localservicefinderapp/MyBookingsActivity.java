package com.example.localservicefinderapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MyBookingsActivity extends AppCompatActivity {
    
    private RecyclerView rvMyBookings;
    private BookingAdapter adapter;
    private List<BookingItem> bookingList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bookings);

        Toolbar toolbar = findViewById(R.id.toolbarBookings);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }
        toolbar.setNavigationOnClickListener(v -> finish());

        rvMyBookings = findViewById(R.id.rvMyBookings);
        rvMyBookings.setLayoutManager(new LinearLayoutManager(this));

        loadMockBookings();
    }

    private void loadMockBookings() {
        // Atleast one booking as requested
        bookingList.add(new BookingItem("Rohit Kumar", "Plumbing Service", "Oct 24, 2023 | 10:00 AM", "Confirmed", "₹250"));
        bookingList.add(new BookingItem("Cool Air Services", "AC Repair", "Oct 26, 2023 | 02:00 PM", "Pending", "₹500"));
        
        adapter = new BookingAdapter(bookingList);
        rvMyBookings.setAdapter(adapter);
    }
}
