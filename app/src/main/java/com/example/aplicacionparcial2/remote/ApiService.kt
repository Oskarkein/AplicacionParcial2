package com.example.aplicacionparcial2.remote

import com.example.aplicacionparcial2.data.model.Product
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("products")
    suspend fun createProduct(@Body product: Product): Response<Product>

    @GET("products")
    suspend fun getProducts(): Response<List<Product>>
}
