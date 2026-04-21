package com.example.localservicefinderapp;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {
    @GET("providers")
    Call<List<Provider>> getProviders(
            @Query("lat") double lat,
            @Query("lng") double lng,
            @Query("service") String serviceType
    );
}
