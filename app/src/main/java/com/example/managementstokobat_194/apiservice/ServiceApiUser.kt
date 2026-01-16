package com.example.managementstokobat_194.apiservice

import com.example.managementstokobat_194.modeldata.DataUser
import retrofit2.http.Body
import retrofit2.http.POST

interface ServiceApiUser {

    @POST("auth/login.php")
    suspend fun loginUser(
        @Body body: Map<String, String>
    ): DataUser

    @POST("auth/register.php")
    suspend fun registerUser(
        @Body body: Map<String, String>
    ): retrofit2.Response<Void>
}

