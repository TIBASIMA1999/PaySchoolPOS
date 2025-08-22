package com.payschool.pos.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object ApiClient {
    // TODO: replace with your server base url
    private var baseUrl: String = "http://10.0.2.2:8000"

    fun setBaseUrl(url: String) { baseUrl = url }

    private fun http(): OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .build()

    fun api(): ApiService = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(MoshiConverterFactory.create())
        .client(http())
        .build()
        .create(ApiService::class.java)
}