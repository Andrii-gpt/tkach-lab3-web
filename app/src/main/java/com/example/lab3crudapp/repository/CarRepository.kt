package com.example.lab3crudapp.repository

import com.example.lab3crudapp.data.CarDao
import com.example.lab3crudapp.data.CarEntity
import kotlinx.coroutines.flow.Flow

class CarRepository(
    private val carDao: CarDao
) {
    val allCars: Flow<List<CarEntity>> = carDao.getAllCars()

    suspend fun getCarById(id: Int): CarEntity? {
        return carDao.getCarById(id)
    }

    suspend fun insertCar(car: CarEntity) {
        carDao.insertCar(car)
    }

    suspend fun updateCar(car: CarEntity) {
        carDao.updateCar(car)
    }

    suspend fun deleteCar(car: CarEntity) {
        carDao.deleteCar(car)
    }
}