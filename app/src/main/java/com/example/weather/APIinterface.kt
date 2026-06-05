package com.example.weather

import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.Call
interface APIinterface {
    @GET("weather")
    fun getWeatherData
                (
        @Query("q")city: String,
        @Query("appid")appid: String,
        @Query("units")units: String

    ) : Call<weatherapp>


}