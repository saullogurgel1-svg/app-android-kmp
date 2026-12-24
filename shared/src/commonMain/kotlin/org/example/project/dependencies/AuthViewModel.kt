package org.example.project.dependencies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val repository: AuthRepository
): ViewModel() {
    private val _state = MutableStateFlow("")
    val state = _state.asStateFlow()

    fun getCensorString(p1: String) {
        viewModelScope.launch {
            val result = repository.testKtor(p1)
            _state.value = result
        }
    }
}