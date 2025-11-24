package com.example.dessertclicker

import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert

class DessertViewModel : ViewModel() {

    private val desserts: List<Dessert> = Datasource.dessertList

    var revenue = 0
        private set

    var dessertsSold = 0
        private set

    var currentDessertIndex = 0
        private set

    val currentDessert: Dessert
        get() = desserts[currentDessertIndex]

    fun onDessertClicked() {
        revenue += currentDessert.price
        dessertsSold++

        // Ganti dessert ketika jumlah sold melewati threshold
        if (currentDessertIndex < desserts.size - 1 &&
            dessertsSold >= desserts[currentDessertIndex + 1].startProductionAmount
        ) {
            currentDessertIndex++
        }
    }
}

//annotation class DessertViewModel