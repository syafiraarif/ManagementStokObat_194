    package com.example.managementstokobat_194.viewmodel.obat

    import androidx.compose.runtime.*
    import androidx.lifecycle.*
    import com.example.managementstokobat_194.modeldata.*
    import com.example.managementstokobat_194.repositori.RepositoryDataKategori
    import com.example.managementstokobat_194.repositori.RepositoryDataObat
    import kotlinx.coroutines.launch

    class ObatEditViewModel(
        savedStateHandle: SavedStateHandle,
        private val repositoryDataObat: RepositoryDataObat,
        private val repositoryDataKategori: RepositoryDataKategori

    ) : ViewModel() {
        var errorMessage by mutableStateOf<String?>(null)
            private set
        private val idObat: Int = checkNotNull(savedStateHandle["idObat"])

        var uiStateObat by mutableStateOf(UIStateObat())
            private set

        init {
            viewModelScope.launch {
                uiStateObat =
                    repositoryDataObat.getObatById(idObat)
                        .toUIStateObat(true)

            }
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

        fun updateUiState(detailObat: DetailObat) {
            uiStateObat =
                UIStateObat(detailObat, validasiInput(detailObat))
        }

        suspend fun editObat(): Boolean {

            if (uiStateObat.detailObat.stok.toIntOrNull() == null) {
                errorMessage = "Stok harus berupa angka"
                return false
            }
            errorMessage = null

            val res = repositoryDataObat.updateObat(
                uiStateObat.detailObat.toDataObat()
            )
            return res.isSuccessful
        }
    }
