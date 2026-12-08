# AuthKit – Plug-and-Play Jetpack Compose Authentication Module

Save 2–3 days of boilerplate UI and validation code. Drop `:auth-kit` into any Jetpack Compose project to get **Login, Register, 6-Digit Auto-Focus OTP, and Forgot Password** screens out of the box.

## Features
- **4 Complete Material 3 Screens:** Login, Register, OTP Verification (with 30s resend timer & auto-submit), and Forgot Password.
- **1-Line Theme Customization:** Change `primaryColor`, `backgroundColor`, and `appLogoRes` via `AuthConfig`.
- **Built-in Form Validation:** Email format check, password length validation, password match check, and clean error banners.
- **Backend Agnostic:** Comes with `DemoAuthRepository` for instant testing and a clean `AuthRepository` interface for Firebase or custom REST APIs.

## Quick Integration (3 Steps)

### 1. Copy the Module
Copy the `auth-kit` folder into your project's root directory.

### 2. Register in `settings.gradle.kts`
```kotlin
include(":app")
include(":auth-kit")