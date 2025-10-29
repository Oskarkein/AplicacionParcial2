package com.example.aplicacionparcial2.ui.theme.detail
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.aplicacionparcial2.R
import com.example.aplicacionparcial2.data.model.Product
import com.example.aplicacionparcial2.databinding.ActivityProductDetailBinding

class ProductDetailActivity : AppCompatActivity() {
    companion object { const val EXTRA_PRODUCT = "extra_product" }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding: ActivityProductDetailBinding =
            DataBindingUtil.setContentView(this, R.layout.activity_product_detail)
        binding.lifecycleOwner = this
        binding.product = intent.getParcelableExtra<Product>(EXTRA_PRODUCT)
    }
}
