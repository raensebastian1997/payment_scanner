package com.isma.trackerrn.ui.login

import android.util.Log
import androidx.lifecycle.ViewModel
import com.isma.trackerrn.data.model.LoginCredentials
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun updateCredentials(credentials: LoginCredentials) {
        _uiState.update {
            it.copy(
                credentials = credentials,
                errorMessage = null,
            )
        }
    }

    fun submit() {
        Log.d("Login", "login apps")
        val credentials = _uiState.value.credentials

        if (credentials.email.isBlank() || credentials.password.isBlank()) {
            _uiState.update {
                it.copy(errorMessage = "Email dan password wajib diisi.")
            }
            return
        }

        _uiState.update {
            it.copy(
                isLoggedIn = true,
                errorMessage = null,
            )
        }
    }

    fun onNavigationHandled() {
        _uiState.update {
            it.copy(isLoggedIn = false)
        }
    }
}
