package com.example.desafio3.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.desafio3.data.model.User
import com.example.desafio3.data.repository.UserRepository
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val repository = UserRepository()

    private val _user = MutableLiveData<User?>()
    val user: LiveData<User?> = _user

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun register(nombre: String, apellido: String, correo: String, pass: String, rol: String, exp: Int, titulo: String) {
        _loading.value = true
        _error.value = null
        viewModelScope.launch {
            val newUser = User(nombre = nombre, apellido = apellido, correo = correo, rol = rol, años_experiencia = exp, titulo_academico = titulo)
            val result = repository.registerUser(newUser, pass)
            if (result.isSuccess) {
                _user.value = result.getOrNull()
            } else {
                _error.value = result.exceptionOrNull()?.message
            }
            _loading.value = false
        }
    }

    fun login(email: String, pass: String) {
        _loading.value = true
        _error.value = null
        viewModelScope.launch {
            val result = repository.loginUser(email, pass)
            if (result.isSuccess) {
                _user.value = result.getOrNull()
            } else {
                _error.value = result.exceptionOrNull()?.message
            }
            _loading.value = false
        }
    }

    fun logout() {
        repository.logout()
        _user.value = null
    }
}
