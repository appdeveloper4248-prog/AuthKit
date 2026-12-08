package com.zivra.authkitdemo

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.zivra.authkit.AuthConfig
import com.zivra.authkit.AuthKit
import com.zivra.authkit.AuthUser
import com.zivra.authkit.ui.LoginScreen
import com.zivra.authkitdemo.ui.theme.AuthKitDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            var loggedInUser by remember { mutableStateOf<AuthUser?>(null) }

            if (loggedInUser == null) {
                AuthKit(
                    config = AuthConfig(
                        primaryColor = Color(0xFF2563EB),
                        enableGoogleSignIn = true,
                        enableOtpLogin = true,
                        enableRegistration = true
                    ),
                    onAuthSuccess = { user ->
                        loggedInUser = user
                    }
                )
            } else {
                // Buyer ki Home Screen yahan aayegi
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Welcome, ${loggedInUser?.name}! (${loggedInUser?.email})")
                }
            }
        }
    }
}
