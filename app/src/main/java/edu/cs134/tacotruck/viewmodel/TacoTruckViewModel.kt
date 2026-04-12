package edu.cs134.tacotruck.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import edu.cs134.tacotruck.model.MenuItem

class TacoTruckViewModel : ViewModel() {

    // NOTE: <List<MenuItem>> tkaes ANY MenuItem
    private val _order = MutableStateFlow<List<MenuItem>>(emptyList())
    val order: StateFlow<List<MenuItem>> = _order

    fun addItem(item: MenuItem) {
        _order.value = _order.value + item
    }

    fun clearOrder() {
        _order.value = emptyList()
    }

    fun getTotal(): Double {
        return _order.value.sumOf { it.price }
    }

    fun getAlert(): String { // NOTE: count() - loops through each item til it matches data
        if (_order.value.count { it.name.contains("Taco")} >= 3)
            return "🌶️ WARNING: Spicy!"
        return ""
    }

    fun getStatus() : String {
        if (_order.value.count() > 10)
            return "🔴 Busy"
        if (_order.value.count() > 6)
            return "🟡 Moderate"
        return "🟢 Available"
    }
}