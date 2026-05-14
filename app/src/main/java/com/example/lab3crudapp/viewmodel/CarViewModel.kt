package com.example.lab3crudapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.lab3crudapp.data.AppDatabase
import com.example.lab3crudapp.data.CarEntity
import com.example.lab3crudapp.repository.CarRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class CarViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CarRepository
    val allCars: Flow<List<CarEntity>>

    init {
        val carDao = AppDatabase.getDatabase(application).carDao()
        repository = CarRepository(carDao)
        allCars = repository.allCars
    }

    fun addCar(
        brand: String,
        model: String,
        year: Int,
        licensePlate: String,
        mileage: Int,
        isAvailable: Boolean
    ) {
        viewModelScope.launch {
            repository.insertCar(
                CarEntity(
                    brand = brand,
                    model = model,
                    year = year,
                    licensePlate = licensePlate,
                    mileage = mileage,
                    isAvailable = isAvailable
                )
            )
        }
    }

    fun updateCar(car: CarEntity) {
        viewModelScope.launch {
            repository.updateCar(car)
        }
    }

    fun deleteCar(car: CarEntity) {
        viewModelScope.launch {
            repository.deleteCar(car)
        }
    }
}