package com.example.revup.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.QuestionAnswer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

data class ActivityItem(
    val id: Int,
    val type: ActivityType,
    val title: String,
    val description: String,
    val time: String
)

enum class ActivityType {
    OFFER, CHAT
}

@Composable
fun ActivityScreen(navController: NavHostController) {
    val dummyActivities = listOf(
        ActivityItem(1, ActivityType.OFFER, "Penawaran Baru", "Seseorang menawar Yamaha Fazzio Anda seharga Rp 21.500.000", "5 menit lalu"),
        ActivityItem(2, ActivityType.CHAT, "Pesan Baru dari Budi", "Apakah STNK masih berlaku? Bisa nego tipis?", "1 jam lalu"),
        ActivityItem(3, ActivityType.OFFER, "Penawaran Diterima", "Anda menerima penawaran untuk Honda Vario 160", "Kemarin"),
        ActivityItem(4, ActivityType.CHAT, "Pesan Baru dari Siti", "Lokasi di mana ya? Mau cek unit langsung.", "3 hari lalu")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Aktivitas Terbaru", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(dummyActivities) { activity ->
                ActivityCard(activity)
            }
        }
    }
}

@Composable
private fun ActivityCard(activity: ActivityItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (activity.type == ActivityType.OFFER) Icons.Default.Info else Icons.Default.QuestionAnswer,
                contentDescription = null,
                modifier = Modifier.size(40.dp).clip(CircleShape),
                tint = if (activity.type == ActivityType.OFFER) Color(0xFF2962FF) else Color(0xFF4CAF50)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Column(modifier = Modifier.padding(start = 16.dp)) {
                Text(activity.title, fontWeight = FontWeight.Bold)
                Text(activity.description, fontSize = 14.sp, color = Color.Gray)
                Text(activity.time, fontSize = 12.sp, color = Color.LightGray, modifier = Modifier.align(Alignment.End))
            }
        }
    }
}