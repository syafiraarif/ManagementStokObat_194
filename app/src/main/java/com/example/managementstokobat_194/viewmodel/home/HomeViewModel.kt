package com.example.managementstokobat_194.viewmodel.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.managementstokobat_194.utils.UserSession

class HomeViewModel : ViewModel() {

    var namaUser by mutableStateOf("")
        private set

    init {
        namaUser = UserSession.currentUser?.nama ?: "User"
    }
}
