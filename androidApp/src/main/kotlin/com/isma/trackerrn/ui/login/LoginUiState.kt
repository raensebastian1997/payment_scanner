package com.isma.trackerrn.ui.login

import com.isma.trackerrn.data.model.LoginCredentials

data class LoginUiState(
    val credentials: LoginCredentials = LoginCredentials(),
    val errorMessage: String? = null,
    val isLoggedIn: Boolean = false,
) {
    val canSubmit: Boolean
        get() = credentials.email.isNotBlank() && credentials.password.isNotBlank()
}
