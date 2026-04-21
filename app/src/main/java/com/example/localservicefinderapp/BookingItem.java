package com.example.localservicefinderapp;

public class BookingItem {
    private String providerName;
    private String serviceName;
    private String date;
    private String status;
    private String price;

    public BookingItem(String providerName, String serviceName, String date, String status, String price) {
        this.providerName = providerName;
        this.serviceName = serviceName;
        this.date = date;
        this.status = status;
        this.price = price;
    }

    public String getProviderName() { return providerName; }
    public String getServiceName() { return serviceName; }
    public String getDate() { return date; }
    public String getStatus() { return status; }
    public String getPrice() { return price; }
}
