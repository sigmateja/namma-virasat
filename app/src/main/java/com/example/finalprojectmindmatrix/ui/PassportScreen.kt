package com.example.finalprojectmindmatrix.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finalprojectmindmatrix.ui.theme.*
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun PassportScreen(viewModel: VirasatViewModel) {
    val isKannada by viewModel.isKannada.collectAsState()
    val visitedSites by viewModel.visitedSites.collectAsState()
    val totalSites = viewModel.allSites.size
    val visitedCount = visitedSites.size
    val progress = if (totalSites > 0) visitedCount.toFloat() / totalSites else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SandstoneCream)
    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(PrimaryDark)
                .padding(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "🗺️",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = if (isKannada) "ನನ್ನ ಪರಂಪರೆಯ ಪ್ರಯಾಣ" else "My Heritage Journey",
                color = White,
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = if (isKannada) "$visitedCount ತಾಣಗಳಿಗೆ ಭೇಟಿ ನೀಡಲಾಗಿದೆ" else "$visitedCount sites visited",
                color = White.copy(alpha = 0.8f),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
            )

            // Progress Bar
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .border(1.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(4.dp)),
                color = TempleGold,
                trackColor = Color.White.copy(alpha = 0.2f),
            )
            Text(
                text = if (isKannada) "೬ ರಲ್ಲಿ $visitedCount ತಾಣಗಳನ್ನು ಅನ್ವೇಷಿಸಲಾಗಿದೆ" else "$visitedCount of 6 sites explored",
                color = White.copy(alpha = 0.9f),
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                textAlign = TextAlign.End
            )
        }

        // List
        if (visitedSites.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "🧳",
                        style = MaterialTheme.typography.titleLarge.copy(fontSize = 64.sp),
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    Text(
                        text = if (isKannada) "ನಿಮ್ಮ ಪಾಸ್‌ಪೋರ್ಟ್ ಖಾಲಿಯಾಗಿದೆ — ಅನ್ವೇಷಿಸಲು ಪ್ರಾರಂಭಿಸಿ!" else "Your passport is empty — start exploring!",
                        color = TextLight,
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(visitedSites.sortedByDescending { it.timestamp }) { record ->
                    StampCard(record, isKannada)
                }
                item { Spacer(modifier = Modifier.height(60.dp)) }
            }
        }
    }
}

@Composable
fun StampCard(record: CheckInRecord, isKannada: Boolean) {
    val dateStr = remember(record.timestamp) {
        val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        sdf.format(Date(record.timestamp))
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Stone, RoundedCornerShape(25.dp))
                    .border(2.dp, PrimaryDark, RoundedCornerShape(25.dp))
                    .rotate(-10f),
                contentAlignment = Alignment.Center
            ) {
                Text("🏛️", style = MaterialTheme.typography.titleMedium)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isKannada) record.nameKn else record.nameEn,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "📍 " + if (isKannada) record.districtKn else record.districtEn,
                    color = TextLight,
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = (if (isKannada) "ಭೇಟಿ ನೀಡಿದ ದಿನಾಂಕ: " else "Visited: ") + dateStr,
                    color = SuccessGreen,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            Text(
                text = "✓",
                color = SuccessGreen.copy(alpha = 0.2f),
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 48.sp),
                modifier = Modifier.rotate(15f)
            )
        }
    }
}
