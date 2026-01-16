package com.example.managementstokobat_194.repositori

import android.app.Application
import com.example.managementstokobat_194.apiservice.*
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

interface ContainerApp {
    val repositoryDataUser: RepositoryDataUser
    val repositoryDataKategori: RepositoryDataKategori
    val repositoryDataObat: RepositoryDataObat
    val repositoryDataTransaksi: RepositoryDataTransaksi
}

class DefaultContainerApp : ContainerApp {

    private val baseUrl = "http://10.0.2.2:8080/obat_api/"

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(
            Json {
                ignoreUnknownKeys = true
                isLenient = true
            }.asConverterFactory("application/json".toMediaType())
        )
        .client(client)
        .build()

    private val serviceApiUser: ServiceApiUser by lazy {
        retrofit.create(ServiceApiUser::class.java)
    }

    private val serviceApiKategori: ServiceApiKategori by lazy {
        retrofit.create(ServiceApiKategori::class.java)
    }

    private val serviceApiObat: ServiceApiObat by lazy {
        retrofit.create(ServiceApiObat::class.java)
    }

    private val serviceApiTransaksi: ServiceApiTransaksi by lazy {
        retrofit.create(ServiceApiTransaksi::class.java)
    }

    override val repositoryDataUser: RepositoryDataUser by lazy {
        JaringanRepositoryDataUser(serviceApiUser)
    }

    override val repositoryDataKategori: RepositoryDataKategori by lazy {
        JaringanRepositoryDataKategori(serviceApiKategori)
    }

    override val repositoryDataObat: RepositoryDataObat by lazy {
        JaringanRepositoryDataObat(serviceApiObat)
    }

    override val repositoryDataTransaksi: RepositoryDataTransaksi by lazy {
        JaringanRepositoryDataTransaksi(serviceApiTransaksi)
    }
}

class AplikasiManagementStokObat : Application() {
    lateinit var containerApp: ContainerApp

    override fun onCreate() {
        super.onCreate()
        containerApp = DefaultContainerApp()
    }
}
