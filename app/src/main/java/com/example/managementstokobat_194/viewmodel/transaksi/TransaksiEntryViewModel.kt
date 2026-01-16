package com.example.managementstokobat_194.viewmodel.transaksi

import android.util.Log
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.managementstokobat_194.modeldata.DetailTransaksi
import com.example.managementstokobat_194.modeldata.RequestTransaksi
import com.example.managementstokobat_194.modeldata.UIStateTransaksi
import com.example.managementstokobat_194.repositori.RepositoryDataTransaksi
import com.example.managementstokobat_194.utils.UserSession

class TransaksiEntryViewModel(
    private val repository: RepositoryDataTransaksi
) : ViewModel() {

    var uiState by mutableStateOf(UIStateTransaksi())
        private set

    var isSubmitting by mutableStateOf(false)
        private set

    fun updateUiState(detail: DetailTransaksi) {
        uiState = uiState.copy(
            detailTransaksi = detail,
            isEntryValid = validasi(detail)
        )
    }

    private fun validasi(d: DetailTransaksi): Boolean {
        return d.obat_id > 0 &&
                d.jumlah.toIntOrNull()?.let { it > 0 } == true &&
                d.jenis_transaksi.isNotBlank()
    }

    suspend fun tambahTransaksi(): Pair<Boolean, String> {

        if (!uiState.isEntryValid || isSubmitting) {
            return Pair(false, "Data belum lengkap")
        }

        val user = UserSession.currentUser
            ?: return Pair(false, "User belum login")

        isSubmitting = true

        return try {
            val data = RequestTransaksi(
                obat_id = uiState.detailTransaksi.obat_id,
                jumlah = uiState.detailTransaksi.jumlah.toInt(),
                jenis_transaksi = uiState.detailTransaksi.jenis_transaksi,
                keterangan = uiState.detailTransaksi.keterangan,
                user_id = user.user_id
            )

            val response = repository.addTransaksi(data)

            if (response.isSuccessful) {
                Pair(true, "")
            } else {
                val error = response.errorBody()?.string() ?: ""
                if (error.contains("Stok tidak mencukupi")) {
                    Pair(false, "Stok obat tidak mencukupi")
                } else {
                    Pair(false, "Gagal menambahkan transaksi")
                }
            }

        } catch (e: Exception) {
            Pair(false, "Terjadi kesalahan")
        } finally {
            isSubmitting = false
        }
    }
}

