package com.azizkhodja.transportapp.viewmodel

import androidx.lifecycle.ViewModel
import com.azizkhodja.transportapp.data.MockData
import com.azizkhodja.transportapp.model.Route
import com.azizkhodja.transportapp.model.Stop
import com.azizkhodja.transportapp.model.Ticket
import com.azizkhodja.transportapp.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class MainUiState(
    val routes: List<Route> = MockData.routes,
    val stops: List<Stop> = MockData.stops,
    val tickets: List<Ticket> = MockData.tickets,
    val user: User = MockData.user,
    val searchQuery: String = "",
    val selectedType: String = "all", // all | bus | metro | taxi | train
    val notificationsEnabled: Boolean = true,
    val nightMode: Boolean = true
)

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    fun setSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun setSelectedType(type: String) {
        _uiState.update { it.copy(selectedType = type) }
    }

    fun toggleNotifications() {
        _uiState.update { it.copy(notificationsEnabled = !it.notificationsEnabled) }
    }

    fun toggleNightMode() {
        _uiState.update { it.copy(nightMode = !it.nightMode) }
    }

    fun filteredRoutes(): List<Route> {
        val state = _uiState.value
        return state.routes.filter { route ->
            val typeMatch = state.selectedType == "all" || route.type == state.selectedType
            val q = state.searchQuery.trim().lowercase()
            val queryMatch = q.isBlank() ||
                    route.number.lowercase().contains(q) ||
                    route.from.lowercase().contains(q) ||
                    route.to.lowercase().contains(q)
            typeMatch && queryMatch
        }
    }

    fun addTicket(route: Route, count: Int, date: String) {
        val newTicket = Ticket(
            id = (_uiState.value.tickets.maxOfOrNull { it.id } ?: 0) + 1,
            routeName = "${route.number}-${typeName(route.type)}",
            direction = "${route.from} → ${route.to}",
            date = date,
            price = route.price * count
        )
        _uiState.update { it.copy(tickets = listOf(newTicket) + it.tickets) }
    }

    private fun typeName(type: String): String = when (type) {
        "bus" -> "avtobus"
        "metro" -> "metro"
        "taxi" -> "taksi"
        "train" -> "poezd"
        else -> type
    }
}
