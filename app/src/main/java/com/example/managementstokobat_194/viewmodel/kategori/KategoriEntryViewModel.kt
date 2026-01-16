package com.example.managementstokobat_194.viewmodel.kategori

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.example.managementstokobat_194.modeldata.*
import com.example.managementstokobat_194.repositori.RepositoryDataKategori
import retrofit2.Response

class KategoriEntryViewModel(
    private val repositoryDataKategori: RepositoryDataKategori
) : ViewModel() {

    var uiStateKategori by mutableStateOf(UIStateKategori())
        private set

    fun updateUiState(detailKategori: DetailKategori) {
        uiStateKategori =
            UIStateKategori(
                detailKategori = detailKategori,
                isEntryValid = validasiInput(detailKategori)
            )
    }

    private fun validasiInput(detail: DetailKategori): Boolean {
        return detail.nama_kategori.isNotBlank()
    }

    suspend fun addKategori() {
        if (uiStateKategori.isEntryValid) {
            val res: Response<Void> =
                repositoryDataKategori.addKategori(
                    uiStateKategori.detailKategori.toDataKategori()
                )

            if (res.isSuccessful) {
                println("Tambah kategori sukses")
            } else {
                println("Tambah kategori gagal")
            }
        }
    }
}
