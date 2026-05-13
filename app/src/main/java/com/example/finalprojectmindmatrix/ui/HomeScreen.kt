package com.example.finalprojectmindmatrix.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import com.example.finalprojectmindmatrix.data.HeritageSite
import com.example.finalprojectmindmatrix.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: VirasatViewModel,
    onNavigateToDetail: (String) -> Unit
) {
    val isKannada by viewModel.isKannada.collectAsState()
    val visitedSites by viewModel.visitedSites.collectAsState()
    val allSites = viewModel.allSites

    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf("All") }

    val filteredSites = allSites.filter {
        val matchesCat = selectedCategory == "All" || it.category == selectedCategory
        val searchLower = searchQuery.lowercase()
        val matchesSearch = it.nameEn.lowercase().contains(searchLower) ||
                it.nameKn.contains(searchLower) ||
                it.district.lowercase().contains(searchLower) ||
                it.districtKn.contains(searchLower)
        matchesCat && matchesSearch
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SandstoneCream)
    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(SandstoneCream)
                .padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "🛕",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Virasat-Namma",
                    style = MaterialTheme.typography.titleLarge,
                    color = PrimaryDark
                )
            }
            Text(
                text = if (isKannada) "ಹತ್ತಿರದ ಪರಂಪರೆಯನ್ನು ಅನ್ವೇಷಿಸಿ" else "Discover nearby heritage",
                style = MaterialTheme.typography.bodyMedium,
                color = TextLight,
                modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
            )

            // Search
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(if (isKannada) "ತಾಣಗಳು ಅಥವಾ ಜಿಲ್ಲೆಯನ್ನು ಹುಡುಕಿ..." else "Search sites or district...") },
                shape = RoundedCornerShape(20.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = DeepSaffron,
                    unfocusedBorderColor = StoneDark,
                    focusedContainerColor = White,
                    unfocusedContainerColor = White
                ),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Chips
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val cats = listOf(
                    "All" to (if (isKannada) "ಎಲ್ಲಾ" else "All"),
                    "Temple" to "🛕 " + (if (isKannada) "ದೇವಾಲಯ" else "Temple"),
                    "Fort" to "🏰 " + (if (isKannada) "ಕೋಟೆ" else "Fort"),
                    "Monolith" to "🗿 " + (if (isKannada) "ಏಕಶಿಲೆ" else "Monolith")
                )
                items(cats) { (cat, label) ->
                    val isSelected = selectedCategory == cat
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) DeepSaffron else White,
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp,
                            if (isSelected) DeepSaffron else StoneDark
                        ),
                        modifier = Modifier.clickable { selectedCategory = cat }
                    ) {
                        Text(
                            text = label,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            color = if (isSelected) White else TextLight,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }

        // List
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            if (filteredSites.isEmpty()) {
                item {
                    Text(
                        text = if (isKannada) "🔍 ಯಾವುದೇ ತಾಣಗಳು ಕಂಡುಬಂದಿಲ್ಲ." else "🔍 No sites found.",
                        modifier = Modifier.fillMaxWidth().padding(40.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        color = TextLight
                    )
                }
            } else {
                items(filteredSites) { site ->
                    val isVisited = visitedSites.any { it.siteId == site.id }
                    SiteCard(site, isKannada, isVisited) {
                        onNavigateToDetail(site.id)
                    }
                }
            }
        }
    }
}

@Composable
fun SiteCard(site: HeritageSite, isKannada: Boolean, isVisited: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            ) {
                Image(
                    painter = painterResource(id = site.imgRes),
                    contentDescription = site.nameEn,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp),
                    color = androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "📍 ${site.distance} km",
                        color = White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
            Column(modifier = Modifier.padding(15.dp)) {
                val icon = when(site.category) {
                    "Temple" -> "🛕"
                    "Fort" -> "🏰"
                    "Monolith" -> "🗿"
                    else -> "🏛️"
                }
                Text(
                    text = if (isVisited) "✅ VISITED" else "$icon ${site.category.uppercase()}",
                    color = PrimaryDark,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    text = if (isKannada) site.nameKn else site.nameEn,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = if (isKannada) site.nameEn else site.nameKn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextLight,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    text = "🗺️ " + (if (isKannada) site.districtKn else site.district),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextLight
                )
            }
        }
    }
}
