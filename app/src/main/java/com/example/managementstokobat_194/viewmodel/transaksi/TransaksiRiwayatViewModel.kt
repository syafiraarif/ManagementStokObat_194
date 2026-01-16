package com.example.managementstokobat_194.viewmodel.transaksi

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.managementstokobat_194.modeldata.DataTransaksi
import com.example.managementstokobat_194.repositori.RepositoryDataTransaksi
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException

sealed interface StatusUiTransaksi {
    data class Success(val transaksi: List<DataTransaksi>) : StatusUiTransaksi
    object Error : StatusUiTransaksi
    object Loading : StatusUiTransaksi
}

class TransaksiRiwayatViewModel(
    private val repositoryDataTransaksi: RepositoryDataTransaksi
) : ViewModel() {

    var listTransaksi: StatusUiTransaksi by mutableStateOf(StatusUiTransaksi.Loading)
        private set

    init {
        loadTransaksi()
    }

    fun loadTransaksi() {
        viewModelScope.launch {
            listTransaksi = StatusUiTransaksi.Loading
            listTransaksi = try {
                StatusUiTransaksi.Success(
                    repositoryDataTransaksi.getTransaksi()
                )
            } catch (e: IOException) {
                StatusUiTransaksi.Error
            } catch (e: HttpException) {
                StatusUiTransaksi.Error
            }
        }
    }

    fun filterTransaksi(
        tanggal: String?,
        jenis: String?,
        obat: String?
    ) {
        viewModelScope.launch {
            listTransaksi = StatusUiTransaksi.Loading
            listTransaksi = try {
                StatusUiTransaksi.Success(
                    repositoryDataTransaksi.filterTransaksi(
                        tanggal,
                        jenis,
                        obat
                    )
                )
            } catch (e: Exception) {
                StatusUiTransaksi.Error
            }
        }
    }

    fun deleteTransaksi(
        id: Int,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                val res = repositoryDataTransaksi.deleteTransaksi(id)
                if (res.isSuccessful) {
                    loadTransaksi()
                    onSuccess()
                } else {
                    onError()
                }
            } catch (e: Exception) {
                onError()
            }
        }
    }
}
