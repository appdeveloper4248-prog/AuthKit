package com.zivra.authkit

import kotlinx.coroutines.delay

interface AuthRepository {
    suspend fun login(email: String, password: String): AuthResult
    suspend fun register(name: String, email: String, password: String): AuthResult
    suspend fun sendPasswordReset(email: String): Result<Unit>
    suspend fun verifyOtp(otp: String): AuthResult
    suspend fun signInWithGoogle(): AuthResult
}

/**
 * Default plug-and-play repository for instant UI testing.
 * Buyers can implement [AuthRepository] to connect Firebase or their own REST API.
 */
class DemoAuthRepository : AuthRepository {
    override suspend fun login(email: String, password: String): AuthResult {
        delay(1000)
        return AuthResult.Success(
            AuthUser(uid = "user_101", name = email.substringBefore("@"), email = email)
        )
    }

    override suspend fun register(name: String, email: String, password: String): AuthResult {
        delay(1000)
        return AuthResult.Success(
            AuthUser(uid = "user_102", name = name, email = email)
        )
    }

    override suspend fun sendPasswordReset(email: String): Result<Unit> {
        delay(1000)
        return Result.success(Unit)
    }

    override suspend fun verifyOtp(otp: String): AuthResult {
        delay(800)
        return if (otp == "123456") {
            AuthResult.Success(
                AuthUser(uid = "user_103", name = "OTP User", email = "otp@example.com")
            )
        } else {
            AuthResult.Error("Invalid OTP. Try 123456 for demo.")
        }
    }

    override suspend fun signInWithGoogle(): AuthResult {
        delay(800)
        return AuthResult.Success(
            AuthUser(uid = "google_104", name = "Google User", email = "user@gmail.com")
        )
    }
}