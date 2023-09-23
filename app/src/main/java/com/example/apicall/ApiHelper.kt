package com.example.apicall

import  retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object ApiHelper {

    private const val baseUrl = "https://api.coingecko.com/"
    fun getInstance(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}