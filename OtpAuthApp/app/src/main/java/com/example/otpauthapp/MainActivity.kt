package com.example.otpauthapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider

import com.example.otpauthapp.ui.LoginScreen
import com.example.otpauthapp.ui.OtpScreen
import com.example.otpauthapp.ui.SessionScreen
import com.example.otpauthapp.viewmodel.AuthViewModel
import com.example.otpauthapp.ui.theme.OtpAuthAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            OtpAuthAppTheme {

                val vm = ViewModelProvider(this)[AuthViewModel::class.java]


                when {
                    vm.state.isLoggedIn -> SessionScreen(vm)
                    vm.state.isOtpSent -> OtpScreen(vm)
                    else -> LoginScreen(vm)
                }
            }
        }
    }
}
