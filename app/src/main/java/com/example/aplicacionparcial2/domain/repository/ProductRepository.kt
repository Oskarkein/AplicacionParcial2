package com.example.aplicacionparcial2.domain.repository

import com.example.aplicacionparcial2.data.model.Product
import com.example.aplicacionparcial2.remote.RetrofitClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ProductRepository {
    suspend fun createProduct(name: String, price: Double, description: String): Result<Product> =
        withContext(Dispatchers.IO) {
            try {
                val body = Product(name = name, price = price, description = description)
                val res = RetrofitClient.api.createProduct(body)
                if (res.isSuccessful && res.body() != null) {
                    Result.success(res.body()!!)
                } else {
                    Result.failure(Exception("Error ${res.code()}: ${res.message()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

    suspend fun getProducts(): Result<List<Product>> = withContext(Dispatchers.IO) {
        try {
            val res = RetrofitClient.api.getProducts()
            if (res.isSuccessful && res.body() != null) {
                Result.success(res.body()!!)
            } else {
                Result.failure(Exception("Error ${res.code()}: ${res.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
