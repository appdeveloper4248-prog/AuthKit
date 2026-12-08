package com.zivra.authkit

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

data class AuthConfig(
    // Theme Colors (Buyer inhe change kar sakega)
    val primaryColor: Color = Color(0xFF6200EE),
    val backgroundColor: Color = Color.White,

    // App Logo (Optional)
    @DrawableRes val appLogoRes: Int? = null,

    // Features Toggle
    val enableGoogleSignIn: Boolean = true,
    val enableRegistration: Boolean = true,
    val enableOtpLogin: Boolean = false, // Agar buyer OTP chahta hai toh isko true karega

    // Legal Links (Terms & Privacy)
    val termsUrl: String = "",
    val privacyUrl: String = ""
)