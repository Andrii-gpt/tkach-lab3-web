package com.example.lab3crudapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lab3crudapp.data.CarEntity
import com.example.lab3crudapp.validation.CarValidation
import com.example.lab3crudapp.validation.ValidationResult
import com.example.lab3crudapp.viewmodel.CarViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CarDetailsScreen(
    viewModel: CarViewModel,
    carToEdit: CarEntity?,
    onBack: () -> Unit
) {
    var brand by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var licensePlate by remember { mutableStateOf("") }
    var mileage by remember { mutableStateOf("") }
    var isAvailable by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(carToEdit) {
        if (carToEdit != null) {
            brand = carToEdit.brand
            model = carToEdit.model
            year = carToEdit.year.toString()
            licensePlate = carToEdit.licensePlate
            mileage = carToEdit.mileage.toString()
            isAvailable = carToEdit.isAvailable
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (carToEdit == null) {
                            "➕ Додати авто"
                        } else {
                            "✏️ Редагувати авто"
                        },
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { paddingValues ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Дані автомобіля",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "Заповніть інформацію про автомобіль автопарку.",
                            style = MaterialTheme.typography.bodyMedium
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        OutlinedTextField(
                            value = brand,
                            onValueChange = { brand = it },
                            label = { Text("Марка") },
                            placeholder = { Text("Наприклад, Toyota") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = model,
                            onValueChange = { model = it },
                            label = { Text("Модель") },
                            placeholder = { Text("Наприклад, Corolla") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = year,
                            onValueChange = { year = it },
                            label = { Text("Рік випуску") },
                            placeholder = { Text("Наприклад, 2018") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = licensePlate,
                            onValueChange = { licensePlate = it },
                            label = { Text("Номерний знак") },
                            placeholder = { Text("Наприклад, AA1234BB") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = mileage,
                            onValueChange = { mileage = it },
                            label = { Text("Пробіг, км") },
                            placeholder = { Text("Наприклад, 85000") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    color = MaterialTheme.colorScheme.surfaceVariant,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = isAvailable,
                                onCheckedChange = { isAvailable = it }
                            )

                            Text(
                                text = if (isAvailable) {
                                    "Авто доступне для використання"
                                } else {
                                    "Авто тимчасово недоступне"
                                },
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }

                if (errorMessage != null) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Text(
                            text = errorMessage ?: "",
                            modifier = Modifier.padding(14.dp),
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                Button(
                    onClick = {
                        val validationResult = CarValidation.validateCarInput(
                            brand = brand,
                            model = model,
                            yearText = year,
                            licensePlate = licensePlate,
                            mileageText = mileage
                        )

                        when (validationResult) {
                            is ValidationResult.Error -> {
                                errorMessage = validationResult.message
                            }

                            is ValidationResult.Success -> {
                                errorMessage = null

                                if (carToEdit == null) {
                                    viewModel.addCar(
                                        brand = brand.trim(),
                                        model = model.trim(),
                                        year = validationResult.year,
                                        licensePlate = licensePlate.trim().uppercase(),
                                        mileage = validationResult.mileage,
                                        isAvailable = isAvailable
                                    )
                                } else {
                                    viewModel.updateCar(
                                        carToEdit.copy(
                                            brand = brand.trim(),
                                            model = model.trim(),
                                            year = validationResult.year,
                                            licensePlate = licensePlate.trim().uppercase(),
                                            mileage = validationResult.mileage,
                                            isAvailable = isAvailable
                                        )
                                    )
                                }

                                onBack()
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (carToEdit == null) {
                            "Зберегти авто"
                        } else {
                            "Зберегти зміни"
                        }
                    )
                }

                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(text = "Назад до списку")
                }

                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}