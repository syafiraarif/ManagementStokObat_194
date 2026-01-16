package com.example.managementstokobat_194.apiservice

import com.example.managementstokobat_194.modeldata.DataKategori
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.*

interface ServiceApiKategori {

    @GET("kategori/get.php")
    suspend fun getKategori(): List<DataKategori>

    @POST("kategori/add.php")
    suspend fun addKategori(
        @Body data: DataKategori
    ): Response<Void>

    @PUT("kategori/update.php")
    suspend fun updateKategori(
        @Body data: DataKategori
    ): Response<Void>

    @DELETE("kategori/delete.php")
    suspend fun deleteKategori(
        @Query("id") id: Int
    ): Response<ResponseBody>

}
