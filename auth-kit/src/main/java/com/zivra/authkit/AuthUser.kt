package com.zivra.authkit

data class AuthUser(
    val uid: String,
    val name: String,
    val email: String,
    val phone: String? = null
)

sealed class AuthResult {
    data class Success(val user: AuthUser) : AuthResult()
    data class Error(val message: String) : AuthResult()
}