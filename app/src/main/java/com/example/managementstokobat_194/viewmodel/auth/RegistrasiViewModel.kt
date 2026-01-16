package com.example.managementstokobat_194.viewmodel.auth

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.managementstokobat_194.repositori.RepositoryDataUser
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException

sealed interface StatusUiRegister {
    object Success : StatusUiRegister
    data class Error(val message: String) : StatusUiRegister
    object Loading : StatusUiRegister
    object EmptyField : StatusUiRegister
}


class RegistrasiViewModel(
    private val repositoryDataUser: RepositoryDataUser
) : ViewModel() {

    var statusUiRegister: StatusUiRegister by mutableStateOf(StatusUiRegister.Loading)
        private set


    fun register(nama: String, username: String, password: String) {

        if (nama.isBlank() || username.isBlank() || password.isBlank()) {
            statusUiRegister = StatusUiRegister.EmptyField
            return
        }

        if (password.length < 8) {
            statusUiRegister = StatusUiRegister.Error("Password minimal 8 karakter")
            return
        }

        viewModelScope.launch {
            statusUiRegister = StatusUiRegister.Loading

            try {
                val response = repositoryDataUser.registerUser(
                    mapOf(
                        "nama" to nama,
                        "username" to username,
                        "password" to password
                    )
                )

                if (response.isSuccessful) {
                    statusUiRegister = StatusUiRegister.Success
                } else {
                    val error = response.errorBody()?.string() ?: ""
                    statusUiRegister =
                        if (error.contains("Username sudah digunakan")) {
                            StatusUiRegister.Error("Username sudah digunakan")
                        } else {
                            StatusUiRegister.Error("Registrasi gagal")
                        }
                }

            } catch (e: Exception) {
                statusUiRegister = StatusUiRegister.Error("Koneksi bermasalah")
            }
        }
    }

}

