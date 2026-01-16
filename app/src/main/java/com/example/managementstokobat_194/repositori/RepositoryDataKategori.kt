package com.example.managementstokobat_194.repositori

import com.example.managementstokobat_194.apiservice.ServiceApiKategori
import com.example.managementstokobat_194.modeldata.DataKategori
import okhttp3.ResponseBody
import retrofit2.Response

interface RepositoryDataKategori {

    suspend fun getKategori(): List<DataKategori>

    suspend fun addKategori(data: DataKategori): Response<Void>

    suspend fun updateKategori(data: DataKategori): Response<Void>

    suspend fun deleteKategori(id: Int): Response<ResponseBody>
}

class JaringanRepositoryDataKategori(
    private val serviceApiKategori: ServiceApiKategori
) : RepositoryDataKategori {

    override suspend fun getKategori(): List<DataKategori> =
        serviceApiKategori.getKategori()

    override suspend fun addKategori(data: DataKategori): Response<Void> =
        serviceApiKategori.addKategori(data)

    override suspend fun updateKategori(data: DataKategori): Response<Void> =
        serviceApiKategori.updateKategori(data)

    override suspend fun deleteKategori(id: Int): Response<ResponseBody> =
        serviceApiKategori.deleteKategori(id)
}
