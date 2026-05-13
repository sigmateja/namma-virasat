package com.example.finalprojectmindmatrix.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.finalprojectmindmatrix.ui.theme.*

@Composable
fun AboutScreen(viewModel: VirasatViewModel) {
    val isKannada by viewModel.isKannada.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SandstoneCream)
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Virasat-Namma",
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 32.sp),
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = if (isKannada) "ಕರ್ನಾಟಕದ ನಾಗರಿಕತೆಯ ನೆನಪನ್ನು ಉಳಿಸುವುದು,\nಒಂದು ಸಮಯದಲ್ಲಿ ಒಂದು ಸ್ಮಾರಕ"
                       else "Preserving Karnataka's civilizational memory,\none monument at a time",
                color = TextLight,
                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                textAlign = TextAlign.Center
            )
        }

        // Body
        Column(modifier = Modifier.padding(20.dp)) {

            // Language Toggle
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = if (isKannada) "ಭಾಷೆಯ ಆದ್ಯತೆ" else "Language Preference",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("English", style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.width(16.dp))
                        Switch(
                            checked = isKannada,
                            onCheckedChange = { viewModel.toggleLanguage() },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = White,
                                checkedTrackColor = DeepSaffron,
                                uncheckedThumbColor = White,
                                uncheckedTrackColor = StoneDark
                            )
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text("ಕನ್ನಡ", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            // How to Use
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = if (isKannada) "ಬಳಸುವುದು ಹೇಗೆ" else "How to Use",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    val steps = if (isKannada) listOf(
                        "ನಿಮ್ಮ ಹತ್ತಿರವಿರುವ ಕರ್ನಾಟಕದ ಪರಂಪರೆಯ ತಾಣಗಳನ್ನು ಅನ್ವೇಷಿಸಲು ಅನ್ವೇಷಿಸಿ ಟ್ಯಾಪ್ ಮಾಡಿ",
                        "ಸೈಟ್‌ಗೆ ಭೇಟಿ ನೀಡಿ, ಚೆಕ್-ಇನ್ ಟ್ಯಾಪ್ ಮಾಡಿ, ಮತ್ತು ಗುಪ್ತ ಸತ್ಯಗಳನ್ನು ಅನ್‌ಲಾಕ್ ಮಾಡಲು ಸೈಟ್‌ನಲ್ಲಿರುವ QR ಕೋಡ್ ಅನ್ನು ಸ್ಕ್ಯಾನ್ ಮಾಡಿ",
                        "ನಿಮ್ಮ ಪ್ರಯಾಣದ ಪಾಸ್‌ಪೋರ್ಟ್ ನಲ್ಲಿ ಸ್ಟ್ಯಾಂಪ್‌ಗಳನ್ನು ಸಂಗ್ರಹಿಸಿ ಮತ್ತು ಎಲ್ಲಾ 6 ಸೈಟ್‌ಗಳನ್ನು ಪೂರ್ಣಗೊಳಿಸಿ!"
                    ) else listOf(
                        "Tap Discover to explore Karnataka's heritage sites near you",
                        "Visit a site, tap Check In, and scan the on-site QR code to unlock hidden facts",
                        "Collect stamps in your Travel Passport and complete all 6 sites!"
                    )

                    steps.forEachIndexed { index, step ->
                        Row(
                            modifier = Modifier.padding(bottom = 12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Surface(
                                shape = RoundedCornerShape(15.dp),
                                color = DeepSaffron,
                                modifier = Modifier.size(30.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "${index + 1}",
                                        color = White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = step,
                                style = MaterialTheme.typography.bodyMedium,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            }

            // Credits
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 80.dp),
                colors = CardDefaults.cardColors(containerColor = White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (isKannada) "ಕ್ರೆಡಿಟ್ಸ್" else "Credits",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 16.dp).align(Alignment.Start)
                    )
                    Text("Archaeological Survey of India (ASI)", color = TextLight, modifier = Modifier.padding(bottom = 4.dp))
                    Text("Karnataka Tourism Board", color = TextLight, modifier = Modifier.padding(bottom = 4.dp))
                    Text("UNESCO World Heritage Programme", color = TextLight, modifier = Modifier.padding(bottom = 16.dp))

                    Text(
                        text = if (isKannada) "ಕರ್ನಾಟಕದ ಪರಂಪರೆಗಾಗಿ ❤️ ಯೊಂದಿಗೆ ಮಾಡಲಾಗಿದೆ" else "Made with ❤️ for Karnataka's heritage",
                        color = PrimaryDark,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
