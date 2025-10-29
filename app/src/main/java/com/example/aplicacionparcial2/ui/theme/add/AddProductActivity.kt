package com.example.aplicacionparcial2.ui.theme.add

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import com.example.aplicacionparcial2.R
import com.example.aplicacionparcial2.databinding.ActivityAddProductBinding
import com.example.aplicacionparcial2.ui.theme.list.ProductListActivity
import com.google.android.material.snackbar.Snackbar

class AddProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddProductBinding
    private val vm: AddProductViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_add_product)
        binding.lifecycleOwner = this
        binding.vm = vm

        vm.message.observe(this, Observer { msg ->
            msg?.let {
                Snackbar.make(binding.root, it, Snackbar.LENGTH_LONG).show()
                vm.clearMessage()
            }
        })

        vm.success.observe(this, Observer { ok ->
            if (ok) {
                startActivity(Intent(this, ProductListActivity::class.java))
                finish()
            }
        })
    }
}
