package com.example.lab3crudapp.validation

object CarValidation {

    const val MIN_CAR_YEAR = 1886
    const val MAX_CAR_YEAR = 2026

    const val MIN_MILEAGE = 0
    const val MAX_MILEAGE = 2_000_000

    const val MIN_LICENSE_PLATE_LENGTH = 4
    const val MAX_LICENSE_PLATE_LENGTH = 12

    const val MAX_BRAND_LENGTH = 40
    const val MAX_MODEL_LENGTH = 40

    fun validateCarInput(
        brand: String,
        model: String,
        yearText: String,
        licensePlate: String,
        mileageText: String
    ): ValidationResult {
        val trimmedBrand = brand.trim()
        val trimmedModel = model.trim()
        val trimmedLicensePlate = licensePlate.trim()

        val parsedYear = yearText.trim().toIntOrNull()
        val parsedMileage = mileageText.trim().toIntOrNull()

        return when {
            trimmedBrand.isBlank() -> {
                ValidationResult.Error("Введіть марку авто")
            }

            trimmedBrand.length > MAX_BRAND_LENGTH -> {
                ValidationResult.Error("Марка авто не повинна перевищувати $MAX_BRAND_LENGTH символів")
            }

            trimmedModel.isBlank() -> {
                ValidationResult.Error("Введіть модель авто")
            }

            trimmedModel.length > MAX_MODEL_LENGTH -> {
                ValidationResult.Error("Модель авто не повинна перевищувати $MAX_MODEL_LENGTH символів")
            }

            parsedYear == null -> {
                ValidationResult.Error("Рік випуску має бути числом")
            }

            parsedYear !in MIN_CAR_YEAR..MAX_CAR_YEAR -> {
                ValidationResult.Error("Рік випуску має бути від $MIN_CAR_YEAR до $MAX_CAR_YEAR")
            }

            trimmedLicensePlate.isBlank() -> {
                ValidationResult.Error("Введіть номерний знак")
            }

            trimmedLicensePlate.length !in MIN_LICENSE_PLATE_LENGTH..MAX_LICENSE_PLATE_LENGTH -> {
                ValidationResult.Error(
                    "Номерний знак має містити від $MIN_LICENSE_PLATE_LENGTH до $MAX_LICENSE_PLATE_LENGTH символів"
                )
            }

            parsedMileage == null -> {
                ValidationResult.Error("Пробіг має бути числом")
            }

            parsedMileage !in MIN_MILEAGE..MAX_MILEAGE -> {
                ValidationResult.Error("Пробіг має бути від $MIN_MILEAGE до $MAX_MILEAGE км")
            }

            else -> {
                ValidationResult.Success(
                    year = parsedYear,
                    mileage = parsedMileage
                )
            }
        }
    }
}

sealed class ValidationResult {
    data class Success(
        val year: Int,
        val mileage: Int
    ) : ValidationResult()

    data class Error(
        val message: String
    ) : ValidationResult()
}