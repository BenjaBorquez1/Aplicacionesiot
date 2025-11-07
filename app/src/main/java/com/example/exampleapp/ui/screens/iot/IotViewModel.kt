package com.example.exampleapp.ui.screens.iot

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay
import kotlin.random.Random

data class IotData(val humidity: Double, val temperature: Double, val active: Boolean)

class IotViewModel : ViewModel() {
    private val _data = MutableStateFlow(IotData(60.0, 23.0, false))
    val data = _data.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                delay(5000)
                val humidity = Random.nextDouble(55.0, 70.0)
                val temperature = Random.nextDouble(20.0, 25.0)
                _data.value = IotData(humidity, temperature, humidity > 60)
            }
        }
    }
}
