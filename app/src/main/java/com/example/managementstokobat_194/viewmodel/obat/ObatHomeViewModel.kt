package com.example.managementstokobat_194.viewmodel.obat

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.managementstokobat_194.modeldata.DataObat
import com.example.managementstokobat_194.repositori.RepositoryDataObat
import kotlinx.coroutines.launch
import okio.IOException
import retrofit2.HttpException


sealed interface StatusUiObat {
    data class Success(val obat: List<DataObat>) : StatusUiObat
    object Error : StatusUiObat
    object Loading : StatusUiObat
}

class ObatHomeViewModel(
    private val repositoryDataObat: RepositoryDataObat
) : ViewModel() {

    var listObat: StatusUiObat by mutableStateOf(StatusUiObat.Loading)
        private set

    init {
        loadObat()
    }

    fun loadObat() {
        viewModelScope.launch {
            listObat = StatusUiObat.Loading
            listObat = try {
                StatusUiObat.Success(repositoryDataObat.getObat())
            } catch (e: IOException) {
                StatusUiObat.Error
            } catch (e: HttpException) {
                StatusUiObat.Error
            }
        }
    }

    fun searchObat(keyword: String) {
        viewModelScope.launch {
            listObat = try {
                StatusUiObat.Success(repositoryDataObat.searchObat(keyword))
            } catch (e: Exception) {
                StatusUiObat.Error
            }
        }
    }
}
