package com.example.managementstokobat_194.apiservice

import com.example.managementstokobat_194.modeldata.DataTransaksi
import com.example.managementstokobat_194.modeldata.RequestTransaksi
import com.example.managementstokobat_194.modeldata.RequestUpdateTransaksi
import retrofit2.Response
import retrofit2.http.*

interface ServiceApiTransaksi {

    @GET("transaksi/get.php")
    suspend fun getTransaksi(): List<DataTransaksi>

    @GET("transaksi/get_one.php")
    suspend fun getTransaksiById(
        @Query("id") transaksiId: Int
    ): DataTransaksi

    @GET("transaksi/filter.php")
    suspend fun filterTransaksi(
        @Query("tanggal") tanggal: String?,
        @Query("jenis") jenis: String?,
        @Query("obat") obat: String?
    ): List<DataTransaksi>

    @POST("transaksi/add.php")
    suspend fun addTransaksi(
        @Body data: RequestTransaksi
    ): Response<Void>

    @POST("transaksi/update.php")
    suspend fun updateTransaksi(
        @Body data: RequestUpdateTransaksi
    ): Response<Void>

    @GET("transaksi/delete.php")
    suspend fun deleteTransaksi(
        @Query("id") transaksiId: Int
    ): Response<Void>
}
