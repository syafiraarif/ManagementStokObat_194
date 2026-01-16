package com.example.managementstokobat_194.viewmodel.auth

import android.content.Context
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.managementstokobat_194.modeldata.DataUser
import com.example.managementstokobat_194.repositori.RepositoryDataUser
import com.example.managementstokobat_194.utils.UserPreferences
import com.example.managementstokobat_194.utils.UserSession
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException

sealed interface StatusUiLogin {
    data class Success(val user: DataUser) : StatusUiLogin
    object Error : StatusUiLogin
    object Loading : StatusUiLogin
    object EmptyField : StatusUiLogin
}

class LoginViewModel(
    private val repositoryDataUser: RepositoryDataUser
) : ViewModel() {

    var statusUiLogin: StatusUiLogin by mutableStateOf(StatusUiLogin.Loading)
        private set

    fun login(username: String, password: String, context: Context) {
        if (username.isBlank() || password.isBlank()) {
            statusUiLogin = StatusUiLogin.EmptyField
            return
        }

        viewModelScope.launch {
            statusUiLogin = StatusUiLogin.Loading
            statusUiLogin = try {

                val user = repositoryDataUser.loginUser(
                    mapOf(
                        "username" to username,
                        "password" to password
                    )
                )

                UserSession.currentUser = user
                UserPreferences.saveUser(context, user)
                StatusUiLogin.Success(user)

            } catch (e: IOException) {
                StatusUiLogin.Error
            } catch (e: HttpException) {
                StatusUiLogin.Error
            }
        }
    }
}
