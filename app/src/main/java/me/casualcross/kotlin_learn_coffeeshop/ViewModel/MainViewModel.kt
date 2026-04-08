package me.casualcross.kotlin_learn_coffeeshop.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import me.casualcross.kotlin_learn_coffeeshop.Domain.BannerModel
import me.casualcross.kotlin_learn_coffeeshop.Domain.CategoryModel
import me.casualcross.kotlin_learn_coffeeshop.Domain.ItemsModel
import me.casualcross.kotlin_learn_coffeeshop.Repository.MainRepository

class MainViewModel: ViewModel() {
    private val repository = MainRepository()

    fun loadBanner(): LiveData<MutableList<BannerModel>>{
        return repository.loadBanner()
    }

    fun loadCategory(): LiveData<MutableList<CategoryModel>>{
        return repository.loadCategory()
    }

    fun loadPopular() : LiveData<MutableList<ItemsModel>>{
        return repository.loadPopular()
    }

    fun loadItems(categoryId: String): LiveData<MutableList<ItemsModel>>{
        return repository.loadItemCategory(categoryId)
    }
}
