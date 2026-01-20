package com.example.revup.ui

import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteScreen(
    navController: NavHostController,
    viewModel: MotorViewModel = viewModel(factory = MotorViewModel.Factory)
) {
    val favoriteMotors by viewModel.favoriteMotors.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Motor Favorit") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (favoriteMotors.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Anda belum memiliki motor favorit.")
                }
            } else {
                LazyColumn {
                    items(favoriteMotors) { motor ->
                        MotorcycleItem(
                            motor = motor,
                            onItemClick = {
                                navController.navigate("detail_screen/${motor.id}")
                            }
                            // onEditClick dan onDeleteClick sengaja tidak disertakan
                        )
                    }
                }
            }
        }
    }
}