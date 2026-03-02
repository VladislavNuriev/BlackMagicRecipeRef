package com.blackmagic.blackmagicrecipe

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {

    private val _username = MutableStateFlow("")
    private val _password = MutableStateFlow("")
    private val _error = MutableStateFlow<String?>(null)

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<LoginUiEvent>()
    val events: SharedFlow<LoginUiEvent> = _events.asSharedFlow()

    init {
        viewModelScope.launch {
            combine(_username, _password, _error) { username, password, error ->
                LoginUiState(
                    username = username,
                    password = password,
                    isLoginButtonActive = username.isNotBlank() && password.isNotBlank(),
                    error = error
                )
            }.collect { newState ->
                _uiState.update { newState }
            }
        }
    }

    fun onUsernameChanged(username: String) {
        _username.update { username }
        clearError()
    }

    fun onPasswordChanged(password: String) {
        _password.update { password }
        clearError()
    }

    fun onLoginClicked() {
        viewModelScope.launch {
            if (_uiState.value.isLoginButtonActive) {
                val isSuccess = checkCredentials(_uiState.value.username, _uiState.value.password)

                if (isSuccess) {
                    _events.emit(LoginUiEvent.LoginSuccessEvent)
                    clearFields()
                } else {
                    setError("Неверный email или пароль")
                }
            } else {
                setError("Заполните все поля")
            }
        }
    }

    private fun checkCredentials(username: String, password: String): Boolean {
        return username.isNotBlank() && password.isNotBlank() &&
                username.contains("@") && password.length >= 6
    }

    private fun clearFields() {
        _username.update { "" }
        _password.update { "" }
    }

    private fun setError(message: String) {
        _error.update { message }
    }

    private fun clearError() {
        _error.update { null }
    }
}