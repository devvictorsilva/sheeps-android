package com.sheeps.sheeps.data.remote.models

import kotlinx.serialization.Serializable

@Serializable
data class LoginDto(
    val email: String,
    val password: String
)

data class LoginResponse(
    val token: String
)