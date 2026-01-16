package com.example.managementstokobat_194.repositori

import com.example.managementstokobat_194.apiservice.ServiceApiObat
import com.example.managementstokobat_194.modeldata.DataObat
import retrofit2.Response

interface RepositoryDataObat {

    suspend fun getObat(): List<DataObat>

    suspend fun getObatById(id: Int): DataObat

    suspend fun searchObat(keyword: String): List<DataObat>

    suspend fun addObat(data: DataObat): Response<Void>

    suspend fun updateObat(data: DataObat): Response<Void>

    suspend fun deleteObat(id: Int): Response<Void>
}

class JaringanRepositoryDataObat(
    private val serviceApiObat: ServiceApiObat
) : RepositoryDataObat {

    override suspend fun getObat(): List<DataObat> =
        serviceApiObat.getObat()

    override suspend fun getObatById(id: Int): DataObat =
        serviceApiObat.getObatById(id)

    override suspend fun searchObat(keyword: String): List<DataObat> =
        serviceApiObat.searchObat(keyword)

    override suspend fun addObat(data: DataObat): Response<Void> =
        serviceApiObat.addObat(data)

    override suspend fun updateObat(data: DataObat): Response<Void> =
        serviceApiObat.updateObat(data)

    override suspend fun deleteObat(id: Int): Response<Void> =
        serviceApiObat.deleteObat(id)
}
