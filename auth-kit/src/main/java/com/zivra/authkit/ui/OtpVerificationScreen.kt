package com.zivra.authkit.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.zivra.authkit.AuthConfig
import kotlinx.coroutines.delay

@Composable
fun OtpVerificationScreen(
    config: AuthConfig = AuthConfig(),
    destinationText: String = "your registered number / email",
    otpLength: Int = 6,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    onVerifyOtpClick: (otp: String) -> Unit,
    onResendOtpClick: () -> Unit = {},
    onBackClick: () -> Unit = {}
) {
    var otpValue by remember { mutableStateOf("") }
    var secondsRemaining by remember { mutableIntStateOf(30) }

    // 30-second countdown timer
    LaunchedEffect(secondsRemaining) {
        if (secondsRemaining > 0) {
            delay(1000L)
            secondsRemaining--
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(config.backgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Verification Code",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1A1A1A)
        )

        Text(
            text = "Enter the $otpLength-digit code sent to\n$destinationText",
            fontSize = 14.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp,
            modifier = Modifier.padding(top = 8.dp, bottom = 28.dp)
        )

        if (!errorMessage.isNullOrBlank()) {
            Surface(
                color = Color(0xFFFFEBEE),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
            ) {
                Text(
                    text = errorMessage,
                    color = Color(0xFFC62828),
                    fontSize = 13.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        // Single BasicTextField rendering 6 individual boxes (Supports SMS Auto-fill & Paste)
        BasicTextField(
            value = otpValue,
            onValueChange = { input ->
                val digitsOnly = input.filter { it.isDigit() }.take(otpLength)
                otpValue = digitsOnly
                if (digitsOnly.length == otpLength && !isLoading) {
                    onVerifyOtpClick(digitsOnly)
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
            decorationBox = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    repeat(otpLength) { index ->
                        val char = otpValue.getOrNull(index)?.toString() ?: ""
                        val isFocused = otpValue.length == index

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .weight(1f)
                                .height(54.dp)
                                .background(
                                    color = if (char.isNotEmpty()) config.primaryColor.copy(alpha = 0.06f) else Color(0xFFF8F9FA),
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .border(
                                    width = if (isFocused || char.isNotEmpty()) 2.dp else 1.dp,
                                    color = when {
                                        isFocused -> config.primaryColor
                                        char.isNotEmpty() -> config.primaryColor.copy(alpha = 0.6f)
                                        else -> Color(0xFFD0D5DD)
                                    },
                                    shape = RoundedCornerShape(12.dp)
                                )
                        ) {
                            Text(
                                text = char,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1A1A1A),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Verify Button
        Button(
            onClick = { onVerifyOtpClick(otpValue) },
            enabled = otpValue.length == otpLength && !isLoading,
            colors = ButtonDefaults.buttonColors(containerColor = config.primaryColor),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    color = Color.White,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(22.dp)
                )
            } else {
                Text(
                    text = "Verify & Continue",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Resend Timer
        if (secondsRemaining > 0) {
            Text(
                text = "Resend code in 00:${secondsRemaining.toString().padStart(2, '0')}",
                color = Color.Gray,
                fontSize = 14.sp
            )
        } else {
            Text(
                text = "Resend OTP",
                color = config.primaryColor,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                modifier = Modifier.clickable {
                    otpValue = ""
                    secondsRemaining = 30
                    onResendOtpClick()
                }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "← Back to Sign In",
            color = Color.Gray,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.clickable { onBackClick() }
        )
    }
}