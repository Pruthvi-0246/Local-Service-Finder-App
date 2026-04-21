package com.example.localservicefinderapp;

import java.io.Serializable;

public class Provider implements Serializable {
    private String id;
    private String name;
    private String serviceType;
    private double rating;
    private double latitude;
    private double longitude;
    private double distance;
    private int price; // Added price per visit
    private String experience; // Added experience years

    public Provider(String id, String name, String serviceType, double rating, double latitude, double longitude, int price, String experience) {
        this.id = id;
        this.name = name;
        this.serviceType = serviceType;
        this.rating = rating;
        this.latitude = latitude;
        this.longitude = longitude;
        this.price = price;
        this.experience = experience;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getServiceType() { return serviceType; }
    public double getRating() { return rating; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }
    public int getPrice() { return price; }
    public String getExperience() { return experience; }
}
