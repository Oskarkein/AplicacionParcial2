package com.example.aplicacionparcial2.ui.theme.list

import androidx.lifecycle.*
import com.example.aplicacionparcial2.data.model.Product
import com.example.aplicacionparcial2.domain.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductListViewModel(
    private val repository: ProductRepository = ProductRepository()
) : ViewModel() {

    private val _products = MutableLiveData<List<Product>>(emptyList())
    val products: LiveData<List<Product>> = _products

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadProducts() {
        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.getProducts()
            _isLoading.value = false
            result.onSuccess { _products.value = it }
                .onFailure { _error.value = it.localizedMessage }
        }
    }

    fun clearError() { _error.value = null }
}
