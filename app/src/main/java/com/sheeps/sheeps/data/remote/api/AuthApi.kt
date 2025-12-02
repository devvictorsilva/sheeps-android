package com.sheeps.sheeps.data.remote.api

import com.sheeps.sheeps.data.remote.models.LoginDto
import com.sheeps.sheeps.data.remote.NetworkModule.client
import com.sheeps.sheeps.data.remote.models.LoginResponse
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.http.*

object AuthApi {
    suspend fun login(email: String, password: String): LoginResponse {
        return client.post("https://192.168") {
            contentType(ContentType.Application.Json)
            setBody(LoginDto(email, password))
        }.body()
    }
}