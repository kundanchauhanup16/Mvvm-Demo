package com.example.mvvmpractice;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("users")  // Example: https://jsonplaceholder.typicode.com/users
    Call<List<User>> getUsers();
}
