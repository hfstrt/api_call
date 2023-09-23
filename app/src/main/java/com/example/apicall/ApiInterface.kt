package com.example.apicall

import com.example.apicall.model.ApiModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiInterface {
    @GET("/api/v3/coins/markets?vs_currency=inr&order=market_cap_desc&per_page=100&page=1&sparkline=false&locale=en")
    suspend fun getApiData(): Response<ApiModel>
}