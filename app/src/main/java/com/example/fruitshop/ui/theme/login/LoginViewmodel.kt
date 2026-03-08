package com.example.fruitshop.ui.theme.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fruitshop.ui.theme.api.RetrofitClient
import com.example.fruitshop.ui.theme.model.UserInfo
import com.example.fruitshop.ui.theme.model.UserLogin
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf<String?>(null)

    fun login(user: UserLogin, onSuccess: () -> Unit) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = RetrofitClient.api.Login(user)
                if (response != null) {
                    onSuccess()
                } else {
                    errorMessage = "Login xatosi"
                }
            } catch (e: Exception) {
                errorMessage = "Xatolik: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }
}