package com.example.revup.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.revup.RevUpApplication
import kotlinx.coroutines.launch

@Composable
fun ProfileScreen(navController: NavHostController) {
    val context = LocalContext.current
    val themeManager = (context.applicationContext as RevUpApplication).themeManager
    val isDarkMode by themeManager.isDarkMode.collectAsState(initial = false)
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Akun Saya", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))

        // --- FOTO PROFIL ---
        Image(
            imageVector = Icons.Default.Person,
            contentDescription = "Foto Profil",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color.LightGray),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(16.dp))

        // --- NAMA AKUN ---
        Text("Admin", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("admin@gmail.com", fontSize = 16.sp, color = Color.Gray)

        Spacer(modifier = Modifier.height(40.dp))

        // --- MENU PENGATURAN ---
        Column(modifier = Modifier.fillMaxWidth()) {
            // Menu Mode Gelap
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Mode Gelap", fontSize = 16.sp)
                Switch(checked = isDarkMode, onCheckedChange = { scope.launch { themeManager.setDarkMode(it) } })
            }
            Divider()

            // Menu Tentang Aplikasi
            ProfileMenuItem(text = "Tentang Aplikasi") { 
                // Di sini Anda bisa navigasi ke layar "Tentang" baru atau menampilkan dialog
            }
            Divider()
        }

        Spacer(modifier = Modifier.weight(1f))

        // --- TOMBOL KELUAR ---
        Button(
            onClick = { 
                navController.navigate("login") { 
                    popUpTo(0) // Membersihkan seluruh back stack
                } 
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Keluar", color = Color.White)
        }
    }
}

@Composable
private fun ProfileMenuItem(text: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = text, fontSize = 16.sp)
        Icon(Icons.Default.ArrowForwardIos, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
    }
}