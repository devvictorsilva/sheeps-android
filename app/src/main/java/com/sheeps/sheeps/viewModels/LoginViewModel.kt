package com.sheeps.sheeps.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sheeps.sheeps.data.remote.api.AuthApi
import kotlinx.coroutines.launch
import android.util.Log

class LoginViewModel : ViewModel() {

    fun login(email: String, password: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            try {
                val user = AuthApi.login(email, password)
                Log.d("Login", "Usuário logado: ${user.token}")
                onResult(true, "Bem-vindo, ${user.token}!")
            } catch (e: Exception) {
                Log.e("Login", "Erro no login: ${e.message}")
                onResult(false, "Erro no login!")
            }
        }
    }
}
