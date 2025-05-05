package si.uni_lj.fri.pbd.pbd2025_lab_8.ui.main

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.LiveData
import si.uni_lj.fri.pbd.pbd2025_lab_8.ProductRepository
import si.uni_lj.fri.pbd.pbd2025_lab_8.Product


class MainViewModel(application: Application?) : AndroidViewModel(application!!) {
    // TODO: add LiveData fields (allProducts and searchResults)
    var allProducts: LiveData<List<Product>>?
    var searchResults: MutableLiveData<List<Product>>

    // TODO: add ProductRepository field
    private val repository: ProductRepository

    // TODO: add functions for inserting, deleting, and finding a product
    fun insertProduct(product: Product) {
        repository.insertProduct(product)
    }

    fun findProduct(name: String) {
        repository.findProduct(name)
    }
    fun deleteProduct(name: String) {
        repository.deleteProduct(name)
    }

    init {
        // TODO: set repository, allProducts, and searchResults
        repository = ProductRepository(application)
        allProducts = repository.allProducts
        searchResults = repository.searchResults
    }

}