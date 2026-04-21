package com.example.localservicefinderapp;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.razorpay.Checkout;
import com.razorpay.PaymentResultListener;

import org.json.JSONObject;

import java.util.Calendar;

public class BookingActivity extends AppCompatActivity implements PaymentResultListener {

    private Provider provider;
    private TextView tvName, tvService, tvStatus, tvSelectedDateTime;
    private Button btnSendRequest, btnPay, btnSubmitReview, btnPickDate, btnPickTime;
    private ProgressBar pbWaiting;
    private LinearLayout layoutPayment, layoutReview;
    private RatingBar ratingBar;
    private String selectedDate = "", selectedTime = "";

    // Reward Launcher
    private final ActivityResultLauncher<Intent> rewardLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    int rewardPoints = result.getData().getIntExtra("points", 0);
                    Toast.makeText(this, "🎉 Reward earned: " + rewardPoints + " coins!", Toast.LENGTH_LONG).show();
                    // You can save these coins to SharedPreferences or a Database here
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        provider = (Provider) getIntent().getSerializableExtra("PROVIDER");

        tvName = findViewById(R.id.tvBookingProviderName);
        tvService = findViewById(R.id.tvBookingService);
        tvStatus = findViewById(R.id.tvStatus);
        tvSelectedDateTime = findViewById(R.id.tvSelectedDateTime);
        btnSendRequest = findViewById(R.id.btnSendRequest);
        btnPay = findViewById(R.id.btnPay);
        btnSubmitReview = findViewById(R.id.btnSubmitReview);
        btnPickDate = findViewById(R.id.btnPickDate);
        btnPickTime = findViewById(R.id.btnPickTime);
        pbWaiting = findViewById(R.id.pbWaiting);
        layoutPayment = findViewById(R.id.layoutPayment);
        layoutReview = findViewById(R.id.layoutReview);
        ratingBar = findViewById(R.id.ratingBar);

        if (provider != null) {
            tvName.setText(provider.getName());
            tvService.setText("Service: " + provider.getServiceType());
        }

        btnPickDate.setOnClickListener(v -> showDatePicker());
        btnPickTime.setOnClickListener(v -> showTimePicker());

        btnSendRequest.setOnClickListener(v -> {
            if (selectedDate.isEmpty() || selectedTime.isEmpty()) {
                Toast.makeText(this, "Please select date and time first", Toast.LENGTH_SHORT).show();
                return;
            }
            sendBookingRequest();
        });

        btnPay.setOnClickListener(v -> startPayment());

        btnSubmitReview.setOnClickListener(v -> {
            float rating = ratingBar.getRating();
            Toast.makeText(this, "Review submitted: " + rating + " stars. Thank you!", Toast.LENGTH_LONG).show();
            finish();
        });

        Checkout.preload(getApplicationContext());
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
            updateDateTimeText();
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void showTimePicker() {
        Calendar c = Calendar.getInstance();
        new TimePickerDialog(this, (view, hourOfDay, minute) -> {
            selectedTime = String.format("%02d:%02d", hourOfDay, minute);
            updateDateTimeText();
        }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
    }

    private void updateDateTimeText() {
        tvSelectedDateTime.setText("Scheduled for: " + selectedDate + " at " + selectedTime);
    }

    private void sendBookingRequest() {
        btnSendRequest.setVisibility(View.GONE);
        btnPickDate.setEnabled(false);
        btnPickTime.setEnabled(false);
        pbWaiting.setVisibility(View.VISIBLE);
        tvStatus.setVisibility(View.VISIBLE);
        tvStatus.setText("Sending booking request...");

        // Simulate backend call and provider acceptance
        new Handler().postDelayed(() -> {
            pbWaiting.setVisibility(View.GONE);
            tvStatus.setText("Booking Confirmed ✅");
            layoutPayment.setVisibility(View.VISIBLE);
        }, 3000);
    }

    private void startPayment() {
        Checkout checkout = new Checkout();
        checkout.setKeyID("rzp_test_YOUR_KEY_ID"); // Use your actual Razorpay Key ID
        
        try {
            JSONObject options = new JSONObject();
            options.put("name", "Local Service Finder");
            options.put("description", "Booking for " + provider.getName());
            options.put("currency", "INR");
            options.put("amount", "30000"); // Amount in paise (30000 = Rs 300)
            options.put("prefill.email", "user@example.com");
            options.put("prefill.contact", "9876543210");

            checkout.open(this, options);
        } catch (Exception e) {
            Toast.makeText(this, "Error in payment: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onPaymentSuccess(String razorpayPaymentID) {
        Toast.makeText(this, "Payment Successful: " + razorpayPaymentID, Toast.LENGTH_SHORT).show();
        layoutPayment.setVisibility(View.GONE);
        layoutReview.setVisibility(View.VISIBLE);
        tvStatus.setText("Job Completed!");

        // Open Reward Mini-Game
        Intent intent = new Intent(this, RewardActivity.class);
        rewardLauncher.launch(intent);
    }

    @Override
    public void onPaymentError(int code, String response) {
        Toast.makeText(this, "Payment Failed: " + response, Toast.LENGTH_SHORT).show();
    }
}
