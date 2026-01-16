package com.example.managementstokobat_194.viewmodel.obat

import androidx.compose.runtime.*
import androidx.lifecycle.*
import com.example.managementstokobat_194.modeldata.DataObat
import com.example.managementstokobat_194.repositori.RepositoryDataObat
import kotlinx.coroutines.launch

sealed interface StatusUiDetailObat {
    data class Success(val obat: DataObat) : StatusUiDetailObat
    object Error : StatusUiDetailObat
    object Loading : StatusUiDetailObat
}

class ObatDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataObat: RepositoryDataObat
) : ViewModel() {

    private val idObat: Int = checkNotNull(savedStateHandle["idObat"])

    var statusUiDetail: StatusUiDetailObat by mutableStateOf(StatusUiDetailObat.Loading)
        private set

    init {
        loadDetail()
    }

    fun loadDetail() {
        viewModelScope.launch {
            statusUiDetail = StatusUiDetailObat.Loading
            statusUiDetail = try {
                StatusUiDetailObat.Success(
                    repositoryDataObat.getObatById(idObat)
                )
            } catch (e: Exception) {
                StatusUiDetailObat.Error
            }
        }
    }
    suspend fun hapusObat(): Boolean {
        return try {
            repositoryDataObat.deleteObat(idObat).isSuccessful
        } catch (e: Exception) {
            false
        }
    }
}

