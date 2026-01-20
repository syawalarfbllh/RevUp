package com.example.revup.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.revup.RevUpApplication
import com.example.revup.data.MotorEntity
import com.example.revup.data.MotorRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MotorViewModel(private val repository: MotorRepository) : ViewModel() {

    private val _dummyMotors = MutableStateFlow(listOf(
        MotorEntity(1001, "Kawasaki Ninja ZX-25R", 105000000, "Sport", "Bekas", "https://images.unsplash.com/photo-1568772585407-9361f9bf3a87", "Kondisi sangat mulus, jarang dipakai, KM rendah.", "B - Jakarta", true, true).apply { isDummy = true },
        MotorEntity(1002, "Honda Vario 160", 26500000, "Matic", "Baru", "https://images.unsplash.com/photo-1622185135505-2d795003994a", "Ready stock semua warna, promo cicilan 0%.", "D - Jabar", true, true).apply { isDummy = true },
        MotorEntity(1003, "Yamaha Fazzio Lux", 22000000, "Matic", "Baru", "https://images.unsplash.com/photo-1591637333184-19aa84b3e01f", "Desain klasik modern, irit bahan bakar.", "L - Jatim", true, true).apply { isDummy = true },
        MotorEntity(1004, "Vespa Sprint S 150", 55000000, "Matic", "Bekas", "https://images.unsplash.com/photo-1449491026613-524df949d8a5", "Warna kuning favorit, servis rutin bengkel resmi.", "B - Banten", true, true).apply { isDummy = true }
    ))
    private val dummyMotors = _dummyMotors.asStateFlow()

    val allMotors: StateFlow<List<MotorEntity>> = repository.getAllMotors().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val combinedMotors: StateFlow<List<MotorEntity>> = allMotors.combine(dummyMotors) { local, dummy ->
        (local + dummy).shuffled()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteMotors: StateFlow<List<MotorEntity>> = repository.getFavoriteMotors().combine(dummyMotors) { local, dummy ->
        local + dummy.filter { it.isFavorite }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun toggleFavorite(motor: MotorEntity) {
        if (motor.isDummy) {
            _dummyMotors.update {
                it.map { dummy -> if (dummy.id == motor.id) dummy.copy(isFavorite = !dummy.isFavorite) else dummy }
            }
        } else {
            viewModelScope.launch { repository.updateFavoriteStatus(motor.id, !motor.isFavorite) }
        }
    }

    fun saveMotor(name: String, price: String, category: String, condition: String, imageUri: String, description: String, address: String, hasBpkb: Boolean, hasStnk: Boolean) {
        viewModelScope.launch { repository.insertMotor(MotorEntity(0, name, price.toLongOrNull() ?: 0, category, condition, imageUri, description, address, hasBpkb, hasStnk)) }
    }

    fun updateMotor(motor: MotorEntity) { viewModelScope.launch { repository.updateMotor(motor) } }
    fun deleteMotor(motor: MotorEntity) { viewModelScope.launch { repository.deleteMotor(motor) } }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as RevUpApplication)
                MotorViewModel(application.repository)
            }
        }
    }
}