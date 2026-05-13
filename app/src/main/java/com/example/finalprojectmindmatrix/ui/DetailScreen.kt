package com.example.finalprojectmindmatrix.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import com.example.finalprojectmindmatrix.data.HeritageSite
import com.example.finalprojectmindmatrix.ui.theme.*

@Composable
fun DetailScreen(
    siteId: String,
    viewModel: VirasatViewModel,
    onBack: () -> Unit,
    onNavigateToScanner: () -> Unit
) {
    val site = viewModel.allSites.find { it.id == siteId } ?: return
    val isKannada by viewModel.isKannada.collectAsState()
    val visitedSites by viewModel.visitedSites.collectAsState()
    val unlockedFacts by viewModel.unlockedFacts.collectAsState()

    val isVisited = visitedSites.any { it.siteId == siteId }
    val isFactUnlocked = unlockedFacts.contains(siteId)

    var selectedTab by remember { mutableStateOf(0) }
    var isAudioPlaying by remember { mutableStateOf(false) }

    val tabsEn = listOf("History", "Architecture", "Legend")
    val tabsKn = listOf("ಇತಿಹಾಸ", "ವಾಸ್ತುಶಿಲ್ಪ", "ದಂತಕಥೆ")
    val currentTabs = if (isKannada) tabsKn else tabsEn

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SandstoneCream)
            .verticalScroll(rememberScrollState())
    ) {
        // Hero Image
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        ) {
            Image(
                painter = painterResource(id = site.imgRes),
                contentDescription = site.nameEn,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            // Back button
            Surface(
                modifier = Modifier
                    .padding(16.dp)
                    .clickable { onBack() },
                color = Color.White.copy(alpha = 0.8f),
                shape = RoundedCornerShape(20.dp)
            ) {
                Text(
                    text = "← Back",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            // Overlay text
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .background(Color.Black.copy(alpha = 0.6f))
                    .padding(16.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(color = DeepSaffron, shape = RoundedCornerShape(4.dp)) {
                        Text(
                            text = "🏛️ ${site.category}",
                            color = White,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                    Surface(color = DeepSaffron, shape = RoundedCornerShape(4.dp)) {
                        Text(
                            text = "📍 ${site.distance} km",
                            color = White,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isKannada) site.nameKn else site.nameEn,
                    color = White,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(
                    text = if (isKannada) site.nameEn else site.nameKn,
                    color = White.copy(alpha = 0.9f),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = if (isKannada) site.dynastyKn else site.dynasty,
                    color = White.copy(alpha = 0.8f),
                    style = MaterialTheme.typography.labelSmall,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }

        // Body
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(
                    onClick = { isAudioPlaying = !isAudioPlaying },
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (isAudioPlaying) PrimaryDark else White,
                        contentColor = if (isAudioPlaying) White else TextDark
                    )
                ) {
                    Text(text = "${if(isAudioPlaying) "⏸" else "▶"} ${if(isKannada) "ಆಡಿಯೋ ಗೈಡ್" else "Audio Guide"}")
                }
                OutlinedButton(
                    onClick = { viewModel.toggleLanguage() },
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = White, contentColor = TextDark)
                ) {
                    Text(text = if(isKannada) "English" else "ಕನ್ನಡ")
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tabs
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent,
                contentColor = DeepSaffron
            ) {
                currentTabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = title,
                                color = if (selectedTab == index) PrimaryDark else TextLight,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tab Content
            val contentEn = listOf(site.history, site.architecture, site.legend)
            val contentKn = listOf(site.historyKn, site.architectureKn, site.legendKn)
            Text(
                text = if (isKannada) contentKn[selectedTab] else contentEn[selectedTab],
                style = MaterialTheme.typography.bodyLarge,
                minLines = 4
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Hidden Fact Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = White),
                border = androidx.compose.foundation.BorderStroke(1.dp, TempleGold),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    if (isFactUnlocked) {
                        Text("✨", style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = if (isKannada) "ಗುಪ್ತ ಸತ್ಯ ಅನ್‌ಲಾಕ್ ಆಗಿದೆ!" else "Hidden Fact Unlocked!",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                        Text(
                            text = if (isKannada) site.hiddenFactKn else site.hiddenFact,
                            style = MaterialTheme.typography.bodyLarge,
                            color = PrimaryDark,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    } else {
                        Text("🔒", style = MaterialTheme.typography.titleLarge)
                        Text(
                            text = if (isKannada) "ಗುಪ್ತ ಸತ್ಯ" else "Hidden Fact",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                        Text(
                            text = if (isKannada) "ಈ ಸ್ಮಾರಕದ ಬಗ್ಗೆ ರಹಸ್ಯ ಸತ್ಯವನ್ನು ಅನ್‌ಲಾಕ್ ಮಾಡಲು ಪರಂಪರೆಯ ತಾಣದಲ್ಲಿರುವ QR ಕೋಡ್ ಅನ್ನು ಸ್ಕ್ಯಾನ್ ಮಾಡಿ!" else "Scan the QR code at the heritage site to unlock a secret fact about this monument!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextLight,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        Button(
                            onClick = onNavigateToScanner,
                            colors = ButtonDefaults.buttonColors(containerColor = DeepSaffron)
                        ) {
                            Text(text = if (isKannada) "📷 ಅನ್‌ಲಾಕ್ ಮಾಡಲು ಸ್ಕ್ಯಾನ್ ಮಾಡಿ" else "📷 Scan QR to Unlock")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Check-in Button
            Button(
                onClick = { if (!isVisited) viewModel.checkIn(site) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isVisited) SuccessGreen else White,
                    contentColor = if (isVisited) White else PrimaryDark
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = if (isVisited) (if (isKannada) "✓ ಭೇಟಿ ನೀಡಲಾಗಿದೆ" else "✓ Visited")
                           else (if (isKannada) "📍 ಇಲ್ಲಿ ಚೆಕ್-ಇನ್ ಮಾಡಿ" else "📍 Check In Here"),
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(modifier = Modifier.height(80.dp)) // Space for bottom nav
        }
    }
}
