package com.example.lab3crudapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.lab3crudapp.data.CarEntity
import com.example.lab3crudapp.screens.CarDetailsScreen
import com.example.lab3crudapp.screens.CarListScreen
import com.example.lab3crudapp.ui.theme.Lab3CrudAppTheme
import com.example.lab3crudapp.viewmodel.CarViewModel

class MainActivity : ComponentActivity() {

    private val carViewModel: CarViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Lab3CrudAppTheme {
                CarFleetApp(viewModel = carViewModel)
            }
        }
    }
}

@Composable
fun CarFleetApp(viewModel: CarViewModel) {
    var currentScreen by remember { mutableStateOf("list") }
    var selectedCar by remember { mutableStateOf<CarEntity?>(null) }

    when (currentScreen) {
        "list" -> {
            CarListScreen(
                viewModel = viewModel,
                onAddCar = {
                    selectedCar = null
                    currentScreen = "details"
                },
                onEditCar = { car ->
                    selectedCar = car
                    currentScreen = "details"
                }
            )
        }

        "details" -> {
            CarDetailsScreen(
                viewModel = viewModel,
                carToEdit = selectedCar,
                onBack = {
                    selectedCar = null
                    currentScreen = "list"
                }
            )
        }
    }
}