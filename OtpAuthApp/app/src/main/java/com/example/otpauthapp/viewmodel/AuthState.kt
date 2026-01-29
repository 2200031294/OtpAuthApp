package com.example.otpauthapp.viewmodel

data class AuthState(
    val email: String = "",
    val isOtpSent: Boolean = false,
    val isLoggedIn: Boolean = false,
    val error: String? = null,
    val sessionStart: Long = 0L
)
