package com.example.aplicacionparcial2.ui.theme.add

import androidx.lifecycle.*
import com.example.aplicacionparcial2.domain.repository.ProductRepository
import kotlinx.coroutines.launch

class AddProductViewModel(
    private val repository: ProductRepository = ProductRepository()
) : ViewModel() {

    val name = MutableLiveData("")
    val price = MutableLiveData("")
    val description = MutableLiveData("")

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    private val _message = MutableLiveData<String?>()
    val message: LiveData<String?> = _message

    private val _success = MutableLiveData(false)
    val success: LiveData<Boolean> = _success

    fun saveProduct() {
        val n = name.value?.trim().orEmpty()
        val p = price.value?.toDoubleOrNull()
        val d = description.value?.trim().orEmpty()

        if (n.isEmpty() || p == null || d.isEmpty()) {
            _message.value = "Completa todos los campos correctamente."
            return
        }

        _isLoading.value = true
        viewModelScope.launch {
            val result = repository.createProduct(n, p, d)
            _isLoading.value = false
            result.onSuccess {
                _message.value = "Producto guardado."
                _success.value = true
            }.onFailure {
                _message.value = "Error: ${it.localizedMessage}"
            }
        }
    }

    fun clearMessage() { _message.value = null }
}
