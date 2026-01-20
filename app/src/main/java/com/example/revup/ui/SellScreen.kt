package com.example.revup.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SellScreen(
    navController: NavHostController,
    viewModel: MotorViewModel = viewModel(factory = MotorViewModel.Factory)
) {
    val myListings by viewModel.allMotors.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Manajemen Iklan") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate("add_edit_motor") },
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Iklan")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            LazyColumn {
                items(myListings) { motor ->
                    MotorcycleItem(
                        motor = motor,
                        onItemClick = {
                            navController.navigate("detail_screen/${motor.id}")
                        },
                        onEditClick = {
                            // Rute yang benar dengan parameter opsional
                            navController.navigate("add_edit_motor?motorId=${motor.id}")
                        },
                        onDeleteClick = { 
                            viewModel.deleteMotor(motor) 
                        }
                    )
                }
            }
        }
    }
}