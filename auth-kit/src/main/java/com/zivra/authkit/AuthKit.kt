package com.zivra.authkit

import androidx.compose.runtime.*
import com.zivra.authkit.ui.ForgotPasswordScreen
import com.zivra.authkit.ui.LoginScreen
import com.zivra.authkit.ui.OtpVerificationScreen
import com.zivra.authkit.ui.RegisterScreen
import kotlinx.coroutines.launch

private enum class AuthScreen {
    LOGIN, REGISTER, OTP, FORGOT_PASSWORD
}

@Composable
fun AuthKit(
    config: AuthConfig = AuthConfig(),
    repository: AuthRepository = remember { DemoAuthRepository() },
    onAuthSuccess: (AuthUser) -> Unit
) {
    var currentScreen by remember { mutableStateOf(AuthScreen.LOGIN) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isResetSent by remember { mutableStateOf(false) }
    var otpDestination by remember { mutableStateOf("your registered number / email") }

    val scope = rememberCoroutineScope()

    fun switchScreen(target: AuthScreen) {
        errorMessage = null
        isResetSent = false
        currentScreen = target
    }

    when (currentScreen) {
        AuthScreen.LOGIN -> {
            LoginScreen(
                config = config,
                isLoading = isLoading,
                errorMessage = errorMessage,
                onLoginClick = { email, password ->
                    scope.launch {
                        isLoading = true
                        errorMessage = null
                        when (val result = repository.login(email, password)) {
                            is AuthResult.Success -> onAuthSuccess(result.user)
                            is AuthResult.Error -> errorMessage = result.message
                        }
                        isLoading = false
                    }
                },
                onGoogleSignInClick = {
                    scope.launch {
                        isLoading = true
                        errorMessage = null
                        when (val result = repository.signInWithGoogle()) {
                            is AuthResult.Success -> onAuthSuccess(result.user)
                            is AuthResult.Error -> errorMessage = result.message
                        }
                        isLoading = false
                    }
                },
                onOtpLoginClick = {
                    otpDestination = "your mobile number (Demo OTP: 123456)"
                    switchScreen(AuthScreen.OTP)
                },
                onForgotPasswordClick = { switchScreen(AuthScreen.FORGOT_PASSWORD) },
                onNavigateToRegister = { switchScreen(AuthScreen.REGISTER) }
            )
        }

        AuthScreen.REGISTER -> {
            RegisterScreen(
                config = config,
                isLoading = isLoading,
                errorMessage = errorMessage,
                onRegisterClick = { name, email, password ->
                    scope.launch {
                        isLoading = true
                        errorMessage = null
                        when (val result = repository.register(name, email, password)) {
                            is AuthResult.Success -> onAuthSuccess(result.user)
                            is AuthResult.Error -> errorMessage = result.message
                        }
                        isLoading = false
                    }
                },
                onNavigateToLogin = { switchScreen(AuthScreen.LOGIN) }
            )
        }

        AuthScreen.OTP -> {
            OtpVerificationScreen(
                config = config,
                destinationText = otpDestination,
                isLoading = isLoading,
                errorMessage = errorMessage,
                onVerifyOtpClick = { otp ->
                    scope.launch {
                        isLoading = true
                        errorMessage = null
                        when (val result = repository.verifyOtp(otp)) {
                            is AuthResult.Success -> onAuthSuccess(result.user)
                            is AuthResult.Error -> errorMessage = result.message
                        }
                        isLoading = false
                    }
                },
                onResendOtpClick = { errorMessage = null },
                onBackClick = { switchScreen(AuthScreen.LOGIN) }
            )
        }

        AuthScreen.FORGOT_PASSWORD -> {
            ForgotPasswordScreen(
                config = config,
                isLoading = isLoading,
                isResetSent = isResetSent,
                errorMessage = errorMessage,
                onSendResetLinkClick = { email ->
                    scope.launch {
                        isLoading = true
                        errorMessage = null
                        repository.sendPasswordReset(email)
                            .onSuccess { isResetSent = true }
                            .onFailure { errorMessage = it.message ?: "Failed to send reset link" }
                        isLoading = false
                    }
                },
                onBackToLoginClick = { switchScreen(AuthScreen.LOGIN) }
            )
        }
    }
}