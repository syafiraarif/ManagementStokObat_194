package com.example.managementstokobat_194.viewmodel.transaksi

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.managementstokobat_194.modeldata.DataTransaksi
import com.example.managementstokobat_194.modeldata.DetailTransaksi
import com.example.managementstokobat_194.modeldata.RequestUpdateTransaksi
import com.example.managementstokobat_194.modeldata.UIStateEditTransaksi
import com.example.managementstokobat_194.repositori.RepositoryDataTransaksi
import com.example.managementstokobat_194.utils.UserSession

class TransaksiEditViewModel(
    private val repository: RepositoryDataTransaksi
) : ViewModel() {

    var uiState by mutableStateOf(UIStateEditTransaksi())
        private set

    var isSubmitting by mutableStateOf(false)
        private set

    fun setDataAwal(data: DataTransaksi) {
        uiState = UIStateEditTransaksi(
            transaksiId = data.transaksi_id,
            detail = DetailTransaksi(
                obat_id = data.obat_id,
                jumlah = data.jumlah.toString(),
                jenis_transaksi = data.jenis_transaksi,
                keterangan = data.keterangan ?: "",
                user_id = data.user_id
            ),
            isValid = true
        )
    }

    fun updateDetail(detail: DetailTransaksi) {
        uiState = uiState.copy(
            detail = detail,
            isValid = validasi(detail)
        )
    }

    private fun validasi(d: DetailTransaksi): Boolean {
        return d.obat_id > 0 &&
                d.jumlah.toIntOrNull()?.let { it > 0 } == true &&
                d.jenis_transaksi.isNotBlank()
    }

    suspend fun editTransaksi(): Boolean {
        if (!uiState.isValid || isSubmitting) return false

        val user = UserSession.currentUser ?: return false
        isSubmitting = true

        return try {
            repository.updateTransaksi(
                RequestUpdateTransaksi(
                    transaksi_id = uiState.transaksiId,
                    obat_id = uiState.detail.obat_id,
                    jumlah = uiState.detail.jumlah.toInt(),
                    jenis_transaksi = uiState.detail.jenis_transaksi,
                    keterangan = uiState.detail.keterangan,
                    user_id = user.user_id
                )
            ).isSuccessful
        } finally {
            isSubmitting = false
        }
    }

    suspend fun loadTransaksiById(id: Int) {
        val data = repository.getTransaksiById(id)
        setDataAwal(data)
    }

}
