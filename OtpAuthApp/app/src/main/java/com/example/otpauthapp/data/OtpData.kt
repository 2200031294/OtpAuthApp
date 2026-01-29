package com.example.otpauthapp.data

data class OtpData(
    val otp: String,
    val timestamp: Long,
    var attemptsLeft: Int = 3
)
