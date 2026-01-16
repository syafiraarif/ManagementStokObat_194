package com.example.managementstokobat_194.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.*
import com.example.managementstokobat_194.repositori.AplikasiManagementStokObat
import com.example.managementstokobat_194.viewmodel.auth.LoginViewModel
import com.example.managementstokobat_194.viewmodel.auth.RegistrasiViewModel
import com.example.managementstokobat_194.viewmodel.kategori.KategoriEntryViewModel
import com.example.managementstokobat_194.viewmodel.kategori.KategoriHomeViewModel
import com.example.managementstokobat_194.viewmodel.obat.*
import com.example.managementstokobat_194.viewmodel.transaksi.*
import com.example.managementstokobat_194.viewmodel.home.HomeViewModel
import com.example.managementstokobat_194.viewmodel.kategori.KategoriEditViewModel

fun CreationExtras.aplikasi(): AplikasiManagementStokObat =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
            as AplikasiManagementStokObat

object PenyediaViewModel {
    val Factory = viewModelFactory {

        initializer {
            LoginViewModel(aplikasi().containerApp.repositoryDataUser)
        }

        initializer {
        val app =
            (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                    as AplikasiManagementStokObat)

            RegistrasiViewModel(app.containerApp.repositoryDataUser)
        }

        initializer {
            HomeViewModel()
        }

        initializer {
            ObatHomeViewModel(aplikasi().containerApp.repositoryDataObat)
        }

        initializer {
            ObatEntryViewModel(
                aplikasi().containerApp.repositoryDataObat,
                aplikasi().containerApp.repositoryDataKategori
            )
        }

        initializer {
            ObatDetailViewModel(
                this.createSavedStateHandle(),
                aplikasi().containerApp.repositoryDataObat
            )
        }

        initializer {
            ObatEditViewModel(
                this.createSavedStateHandle(),
                aplikasi().containerApp.repositoryDataObat,
                aplikasi().containerApp.repositoryDataKategori
            )
        }

        initializer {
            TransaksiEntryViewModel(
                aplikasi().containerApp.repositoryDataTransaksi
            )
        }

        initializer {
            TransaksiEditViewModel(
                aplikasi().containerApp.repositoryDataTransaksi
            )
        }

        initializer {
            val app =
                (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as AplikasiManagementStokObat)

            KategoriHomeViewModel(
                app.containerApp.repositoryDataKategori
            )
        }

        initializer {
            TransaksiRiwayatViewModel(
                aplikasi().containerApp.repositoryDataTransaksi
            )
        }

        initializer {
            val app =
                (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                        as AplikasiManagementStokObat)

            KategoriEntryViewModel(
                app.containerApp.repositoryDataKategori
            )
        }

        initializer {
            KategoriEditViewModel(
                this.createSavedStateHandle(),
                aplikasi().containerApp.repositoryDataKategori
            )
        }
    }
}
