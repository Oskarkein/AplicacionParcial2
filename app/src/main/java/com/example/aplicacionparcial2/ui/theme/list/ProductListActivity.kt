package com.example.aplicacionparcial2.ui.theme.list

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager   // 👈 IMPORTA ESTO
import com.example.aplicacionparcial2.R
import com.example.aplicacionparcial2.data.model.Product
import com.example.aplicacionparcial2.databinding.ActivityProductListBinding
import com.example.aplicacionparcial2.ui.theme.detail.ProductDetailActivity
import com.google.android.material.snackbar.Snackbar

class ProductListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductListBinding
    private val vm = ProductListViewModel()
    private val adapter = ProductAdapter { goToDetail(it) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_product_list)
        binding.lifecycleOwner = this
        binding.vm = vm

        // 👇 SIN ESTO NO SE VE NADA
        binding.recyclerProducts.layoutManager = LinearLayoutManager(this)
        binding.recyclerProducts.adapter = adapter

        vm.products.observe(this, Observer {
            adapter.submitList(it)
            // Opcional: feedback para saber que cargó
            Snackbar.make(binding.root, "Productos cargados: ${it.size}", Snackbar.LENGTH_SHORT).show()
        })

        vm.error.observe(this, Observer { msg ->
            msg?.let {
                Snackbar.make(binding.root, it, Snackbar.LENGTH_LONG).show()
                vm.clearError()
            }
        })

        vm.loadProducts()
    }

    private fun goToDetail(product: Product) {
        val i = Intent(this, ProductDetailActivity::class.java)
        i.putExtra(ProductDetailActivity.EXTRA_PRODUCT, product)
        startActivity(i)
    }
}
