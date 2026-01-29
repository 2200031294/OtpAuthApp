package com.example.otpauthapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.otpauthapp.viewmodel.AuthViewModel

@Composable
fun OtpScreen(vm: AuthViewModel) {

    var otp by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(24.dp)
    ) {

        OutlinedTextField(
            value = otp,
            onValueChange = { otp = it },
            label = { Text("Enter OTP") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { vm.verifyOtp(otp) }) {
            Text("Verify OTP")
        }

        vm.state.error?.let {
            Spacer(modifier = Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}
