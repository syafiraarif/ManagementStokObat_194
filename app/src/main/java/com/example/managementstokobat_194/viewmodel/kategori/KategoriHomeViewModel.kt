package com.example.managementstokobat_194.viewmodel.kategori

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.managementstokobat_194.modeldata.DataKategori
import com.example.managementstokobat_194.repositori.RepositoryDataKategori
import kotlinx.coroutines.launch


sealed interface StatusUiKategori {
    data class Success(val kategori: List<DataKategori>) : StatusUiKategori
    object Error : StatusUiKategori
    object Loading : StatusUiKategori
}

class KategoriHomeViewModel(
    private val repositoryDataKategori: RepositoryDataKategori
) : ViewModel() {

    var listKategori: StatusUiKategori by mutableStateOf(StatusUiKategori.Loading)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        loadKategori()
    }

    fun loadKategori() {
        viewModelScope.launch {
            listKategori = StatusUiKategori.Loading
            listKategori = try {
                StatusUiKategori.Success(
                    repositoryDataKategori.getKategori()
                )
            } catch (e: Exception) {
                StatusUiKategori.Error
            }
        }
    }

    fun deleteKategori(id: Int) {
        viewModelScope.launch {
            try {
                val response = repositoryDataKategori.deleteKategori(id)

                if (response.isSuccessful) {
                    loadKategori()
                } else {
                    errorMessage = response.errorBody()
                        ?.string()
                        ?.replace("{\"message\":\"", "")
                        ?.replace("\"}", "")
                        ?: "Gagal menghapus kategori"
                }

            } catch (e: Exception) {
                errorMessage = "Terjadi kesalahan koneksi"
            }
        }
    }
    fun clearError() {
        errorMessage = null
    }
}



