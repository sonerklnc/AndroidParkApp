package com.example.parkappandroid.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parkappandroid.data.model.Park
import com.example.parkappandroid.data.model.ParkDetay
import com.example.parkappandroid.data.repository.ParkRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<out T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

class ParkViewModel(private val repository: ParkRepository = ParkRepository()) : ViewModel() {

    private val _parkListState = MutableStateFlow<UiState<List<Park>>>(UiState.Loading)
    val parkListState: StateFlow<UiState<List<Park>>> = _parkListState.asStateFlow()

    private val _parkDetayState = MutableStateFlow<UiState<ParkDetay>>(UiState.Loading)
    val parkDetayState: StateFlow<UiState<ParkDetay>> = _parkDetayState.asStateFlow()

    private val _filteredParkList = MutableStateFlow<List<Park>>(emptyList())
    val filteredParkList: StateFlow<List<Park>> = _filteredParkList.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        loadParkList()
    }

    fun loadParkList() {
        viewModelScope.launch {
            _parkListState.value = UiState.Loading
            repository.getParkList().fold(
                onSuccess = { parks ->
                    _parkListState.value = UiState.Success(parks)
                    _filteredParkList.value = parks
                },
                onFailure = { error ->
                    _parkListState.value = UiState.Error(error.message ?: "Bilinmeyen hata")
                }
            )
        }
    }

    fun loadParkDetay(parkId: Int) {
        viewModelScope.launch {
            _parkDetayState.value = UiState.Loading
            repository.getParkDetay(parkId).fold(
                onSuccess = { parkDetay ->
                    _parkDetayState.value = UiState.Success(parkDetay)
                },
                onFailure = { error ->
                    _parkDetayState.value = UiState.Error(error.message ?: "Bilinmeyen hata")
                }
            )
        }
    }

    fun searchParks(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            when (val state = _parkListState.value) {
                is UiState.Success -> {
                    val filtered = if (query.isBlank()) {
                        state.data
                    } else {
                        state.data.filter { park ->
                            park.parkAdi?.contains(query, ignoreCase = true) == true ||
                                    park.ilce?.contains(query, ignoreCase = true) == true ||
                                    park.parkTipi?.contains(query, ignoreCase = true) == true
                        }
                    }
                    _filteredParkList.value = filtered
                }

                else -> {}
            }
        }
    }

    fun filterByDistrict(district: String) {
        viewModelScope.launch {
            when (val state = _parkListState.value) {
                is UiState.Success -> {
                    val filtered = if (district.isBlank()) {
                        state.data
                    } else {
                        state.data.filter { it.ilce == district }
                    }
                    _filteredParkList.value = filtered
                }

                else -> {}
            }
        }
    }

    fun refresh() {
        loadParkList()
    }
}

