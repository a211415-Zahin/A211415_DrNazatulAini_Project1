package com.example.a211415_drnazatulaini_project1

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class AppViewModel(application: Application) : AndroidViewModel(application) {
    private val cartDao = AppDatabase.getDatabase(application).cartDao()
    
    val cartItems: Flow<List<ProductData>> = cartDao.getAllItems()

    fun addToCart(product: ProductData) {
        viewModelScope.launch {
            cartDao.insert(product)
        }
    }


}
