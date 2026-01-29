package com.example.otpauthapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.otpauthapp.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun SessionScreen(vm: AuthViewModel) {

    var seconds by remember { mutableStateOf(0L) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(1000)
            seconds = (System.currentTimeMillis() - vm.state.sessionStart) / 1000
        }
    }

    Column(
        modifier = Modifier.padding(24.dp)
    ) {

        Text("Session Duration: ${seconds / 60}:${seconds % 60}")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { vm.logout() }) {
            Text("Logout")
        }
    }
}
