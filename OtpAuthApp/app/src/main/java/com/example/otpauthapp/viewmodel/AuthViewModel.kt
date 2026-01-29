package com.example.otpauthapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.otpauthapp.data.OtpManager
import timber.log.Timber

class AuthViewModel : ViewModel() {

    private val otpManager = OtpManager()

    var state = AuthState()
        private set

    fun updateEmail(email: String) {
        state = state.copy(email = email)
    }

    fun sendOtp() {
        otpManager.generateOtp(state.email)
        state = state.copy(
            isOtpSent = true,
            error = null
        )
    }

    fun verifyOtp(otp: String) {
        val result = otpManager.validateOtp(state.email, otp)

        if (result == "SUCCESS") {
            state = state.copy(
                isLoggedIn = true,
                sessionStart = System.currentTimeMillis(),
                error = null
            )
        } else {
            state = state.copy(error = result)
        }
    }

    fun logout() {
        Timber.d("Logout")
        otpManager.clearOtp(state.email)
        state = AuthState()
    }
}
