package com.example.managementstokobat_194.repositori

import com.example.managementstokobat_194.apiservice.ServiceApiUser
import com.example.managementstokobat_194.modeldata.DataUser
import retrofit2.Response

interface RepositoryDataUser {

    suspend fun loginUser(body: Map<String, String>): DataUser

    suspend fun registerUser(body: Map<String, String>): Response<Void>
}

class JaringanRepositoryDataUser(
    private val serviceApiUser: ServiceApiUser
) : RepositoryDataUser {

    override suspend fun loginUser(body: Map<String, String>): DataUser =
        serviceApiUser.loginUser(body)

    override suspend fun registerUser(body: Map<String, String>): Response<Void> =
        serviceApiUser.registerUser(body)
}
