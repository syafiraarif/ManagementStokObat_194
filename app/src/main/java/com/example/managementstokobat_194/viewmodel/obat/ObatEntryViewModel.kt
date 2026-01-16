package com.example.managementstokobat_194.viewmodel.obat

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.managementstokobat_194.modeldata.DataKategori
import com.example.managementstokobat_194.modeldata.DetailObat
import com.example.managementstokobat_194.modeldata.UIStateObat
import com.example.managementstokobat_194.modeldata.toDataObat
import com.example.managementstokobat_194.repositori.RepositoryDataKategori
import com.example.managementstokobat_194.repositori.RepositoryDataObat
import kotlinx.coroutines.launch

class ObatEntryViewModel(
    private val repositoryDataObat: RepositoryDataObat,
    private val repositoryDataKategori: RepositoryDataKategori
) : ViewModel() {

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var uiStateObat by mutableStateOf(UIStateObat())
        private set

    fun updateUiState(detailObat: DetailObat) {
        uiStateObat =
            UIStateObat(detailObat, validasiInput(detailObat))
    }

    var listKategori by mutableStateOf<List<DataKategori>>(emptyList())
        private set

    init {
        loadKategori()
    }
    private fun loadKategori() {
        viewModelScope.launch {
            listKategori = repositoryDataKategori.getKategori()
        }
    }

    private fun validasiInput(ui: DetailObat): Boolean {
        return ui.nama_obat.isNotBlank()
                && ui.kategori_id != 0
                && ui.satuan.isNotBlank()
                && ui.stok.isNotBlank()
                && ui.tgl_kadaluarsa.isNotBlank()
    }

    suspend fun addObat(): Boolean {

        if (uiStateObat.detailObat.stok.toIntOrNull() == null) {
            errorMessage = "Stok harus berupa angka"
            return false
        }

        errorMessage = null

        val res = repositoryDataObat.addObat(
            uiStateObat.detailObat.toDataObat()
        )
        return res.isSuccessful
    }
}
