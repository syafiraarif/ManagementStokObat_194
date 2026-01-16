package com.example.managementstokobat_194.viewmodel.kategori

import androidx.compose.runtime.*
import androidx.lifecycle.*
import com.example.managementstokobat_194.modeldata.*
import com.example.managementstokobat_194.repositori.RepositoryDataKategori
import com.example.managementstokobat_194.view.route.kategori.DestinasiKategoriEdit
import kotlinx.coroutines.launch
import retrofit2.Response

class KategoriEditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataKategori: RepositoryDataKategori
) : ViewModel() {

    private val idKategori: Int =
        checkNotNull(savedStateHandle[DestinasiKategoriEdit.ID_KATEGORI])

    var uiStateKategori by mutableStateOf(UIStateKategori())
        private set

    init {
        viewModelScope.launch {
            uiStateKategori =
                repositoryDataKategori.getKategori()
                    .first { it.kategori_id == idKategori }
                    .toUIStateKategori(true)
        }
    }

    fun updateUiState(detailKategori: DetailKategori) {
        uiStateKategori = UIStateKategori(
            detailKategori = detailKategori,
            isEntryValid = detailKategori.nama_kategori.isNotBlank()
        )
    }

    suspend fun editKategori() {
        if (uiStateKategori.isEntryValid) {
            val response: Response<Void> =
                repositoryDataKategori.updateKategori(
                    uiStateKategori.detailKategori.toDataKategori()
                )
            if (response.isSuccessful) {
                println("Update kategori sukses")
            }
        }
    }
}
