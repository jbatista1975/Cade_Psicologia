package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.outlined.People
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.PatientViewModel
import com.example.ui.screens.ScreenPatients
import com.example.ui.screens.ScreenRegister
import com.example.ui.theme.MyApplicationTheme

enum class AppTab {
    REGISTER,
    PATIENTS
}

class MainActivity : ComponentActivity() {
    private val viewModel: PatientViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var currentTab by remember { mutableStateOf(AppTab.REGISTER) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar(
                            modifier = Modifier.testTag("app_bottom_bar"),
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 8.dp
                        ) {
                            NavigationBarItem(
                                selected = currentTab == AppTab.REGISTER,
                                onClick = { currentTab = AppTab.REGISTER },
                                label = { Text("Cadastrar", fontWeight = FontWeight.Bold) },
                                icon = {
                                    Icon(
                                        imageVector = if (currentTab == AppTab.REGISTER) Icons.Filled.PersonAdd else Icons.Outlined.PersonAdd,
                                        contentDescription = "Aba Cadastrar"
                                    )
                                },
                                modifier = Modifier.testTag("tab_register_button")
                            )
                            NavigationBarItem(
                                selected = currentTab == AppTab.PATIENTS,
                                onClick = { currentTab = AppTab.PATIENTS },
                                label = { Text("Pacientes", fontWeight = FontWeight.Bold) },
                                icon = {
                                    Icon(
                                        imageVector = if (currentTab == AppTab.PATIENTS) Icons.Filled.People else Icons.Outlined.People,
                                        contentDescription = "Aba Pacientes"
                                    )
                                },
                                modifier = Modifier.testTag("tab_patients_button")
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (currentTab) {
                            AppTab.REGISTER -> {
                                ScreenRegister(
                                    viewModel = viewModel,
                                    onNavigateToPatients = { currentTab = AppTab.PATIENTS }
                                )
                            }
                            AppTab.PATIENTS -> {
                                ScreenPatients(
                                    viewModel = viewModel,
                                    onNavigateToRegister = { currentTab = AppTab.REGISTER }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
