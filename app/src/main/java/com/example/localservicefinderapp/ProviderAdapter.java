package com.example.localservicefinderapp;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProviderAdapter extends RecyclerView.Adapter<ProviderAdapter.ViewHolder> {

    private List<Provider> providers;
    private OnProviderClickListener listener;

    public interface OnProviderClickListener {
        void onProviderClick(Provider provider);
    }

    public ProviderAdapter(List<Provider> providers, OnProviderClickListener listener) {
        this.providers = providers;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_provider, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Provider provider = providers.get(position);
        holder.tvName.setText(provider.getName());
        holder.tvService.setText(provider.getServiceType());
        holder.tvRating.setText("⭐ " + provider.getRating());
        holder.tvDistance.setText(String.format("📍 %.1f km away", provider.getDistance()));
        
        // Dynamic price from Provider object
        holder.tvPrice.setText("₹" + provider.getPrice() + " visit");

        holder.btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:9876543210")); // Demo number
            v.getContext().startActivity(intent);
        });

        holder.btnBook.setOnClickListener(v -> listener.onProviderClick(provider));
        holder.itemView.setOnClickListener(v -> listener.onProviderClick(provider));
    }

    @Override
    public int getItemCount() {
        return providers.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvService, tvRating, tvDistance, tvPrice;
        Button btnCall, btnBook;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvProviderName);
            tvService = itemView.findViewById(R.id.tvProviderService);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvDistance = itemView.findViewById(R.id.tvDistance);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            btnCall = itemView.findViewById(R.id.btnCallProvider);
            btnBook = itemView.findViewById(R.id.btnBookProvider);
        }
    }
}
