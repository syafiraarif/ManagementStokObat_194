package com.example.managementstokobat_194.repositori

import com.example.managementstokobat_194.apiservice.ServiceApiTransaksi
import com.example.managementstokobat_194.modeldata.DataTransaksi
import com.example.managementstokobat_194.modeldata.RequestTransaksi
import com.example.managementstokobat_194.modeldata.RequestUpdateTransaksi
import retrofit2.Response

interface RepositoryDataTransaksi {

    suspend fun getTransaksi(): List<DataTransaksi>

    suspend fun filterTransaksi(
        tanggal: String?,
        jenis: String?,
        obat: String?
    ): List<DataTransaksi>

    suspend fun addTransaksi(data: RequestTransaksi): Response<Void>

    suspend fun getTransaksiById(transaksiId: Int): DataTransaksi

    suspend fun updateTransaksi(data: RequestUpdateTransaksi): Response<Void>

    suspend fun deleteTransaksi(transaksiId: Int): Response<Void>
}

class JaringanRepositoryDataTransaksi(
    private val serviceApiTransaksi: ServiceApiTransaksi
) : RepositoryDataTransaksi {

    override suspend fun getTransaksi(): List<DataTransaksi> =
        serviceApiTransaksi.getTransaksi()

    override suspend fun getTransaksiById(
        transaksiId: Int
    ): DataTransaksi =
        serviceApiTransaksi.getTransaksiById(transaksiId)

    override suspend fun filterTransaksi(
        tanggal: String?,
        jenis: String?,
        obat: String?
    ): List<DataTransaksi> =
        serviceApiTransaksi.filterTransaksi(tanggal, jenis, obat)

    override suspend fun addTransaksi(data: RequestTransaksi): Response<Void> =
        serviceApiTransaksi.addTransaksi(data)

    override suspend fun updateTransaksi(
        data: RequestUpdateTransaksi
    ): Response<Void> =
        serviceApiTransaksi.updateTransaksi(data)

    override suspend fun deleteTransaksi(
        transaksiId: Int
    ): Response<Void> =
        serviceApiTransaksi.deleteTransaksi(transaksiId)
}
