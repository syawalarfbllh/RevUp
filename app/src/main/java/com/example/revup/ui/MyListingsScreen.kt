package com.example.revup.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.revup.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyListingsScreen(
    navController: NavHostController,
    viewModel: MotorViewModel = viewModel(factory = MotorViewModel.Factory)
) {
    val myListings by viewModel.allMotors.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Iklan Saya") }
            )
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
                            navController.navigate(Screen.Detail.createRoute(motor.id))
                        },
                        onEditClick = {
                            navController.navigate(Screen.Edit.createRoute(motor.id))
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