package com.example.otpauthapp.data

import timber.log.Timber
import kotlin.random.Random

class OtpManager {

    private val otpMap = mutableMapOf<String, OtpData>()
    private val expiryTime = 60_000L // 60 seconds

    fun generateOtp(email: String): String {
        val otp = Random.nextInt(100000, 999999).toString()

        otpMap[email] = OtpData(
            otp = otp,
            timestamp = System.currentTimeMillis(),
            attemptsLeft = 3
        )

        Timber.d("OTP generated for $email : $otp")
        return otp
    }

    fun validateOtp(email: String, enteredOtp: String): String {
        val data = otpMap[email] ?: return "No OTP generated"

        if (System.currentTimeMillis() - data.timestamp > expiryTime) {
            return "OTP expired"
        }

        if (data.attemptsLeft <= 0) {
            return "Maximum attempts exceeded"
        }

        return if (data.otp == enteredOtp) {
            Timber.d("OTP validation success")
            "SUCCESS"
        } else {
            data.attemptsLeft--
            Timber.d("OTP validation failure")
            "Wrong OTP. Attempts left: ${data.attemptsLeft}"
        }
    }

    fun clearOtp(email: String) {
        otpMap.remove(email)
    }
}
