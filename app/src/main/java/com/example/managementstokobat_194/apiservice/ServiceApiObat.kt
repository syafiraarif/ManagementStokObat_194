package com.example.managementstokobat_194.apiservice

import com.example.managementstokobat_194.modeldata.DataObat
import retrofit2.Response
import retrofit2.http.*

interface ServiceApiObat {

    @GET("obat/get.php")
    suspend fun getObat(): List<DataObat>

    @GET("obat/search.php")
    suspend fun searchObat(
        @Query("keyword") keyword: String
    ): List<DataObat>

    @GET("obat/get_one.php")
    suspend fun getObatById(
        @Query("id") id: Int
    ): DataObat

    @POST("obat/add.php")
    suspend fun addObat(
        @Body data: DataObat
    ): Response<Void>

    @PUT("obat/update.php")
    suspend fun updateObat(
        @Body data: DataObat
    ): Response<Void>

    @DELETE("obat/delete.php")
    suspend fun deleteObat(
        @Query("id") id: Int
    ): Response<Void>
}
