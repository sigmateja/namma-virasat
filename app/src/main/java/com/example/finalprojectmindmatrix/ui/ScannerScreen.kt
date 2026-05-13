package com.example.finalprojectmindmatrix.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.example.finalprojectmindmatrix.ui.theme.*
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.common.InputImage
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.concurrent.Executors

@Composable
fun ScannerScreen(
    viewModel: VirasatViewModel,
    onNavigateToDetail: (String) -> Unit
) {
    val isKannada by viewModel.isKannada.collectAsState()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
    }

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    var toastMessage by remember { mutableStateOf<String?>(null) }
    val coroutineScope = rememberCoroutineScope()

    fun handleScanResult(qrData: String) {
        val site = viewModel.allSites.find { it.id == qrData }
        if (site != null) {
            viewModel.unlockFact(site.id)
            viewModel.checkIn(site) // Auto check-in
            toastMessage = if (isKannada) "ರಹಸ್ಯ ಸತ್ಯ ಅನ್‌ಲಾಕ್ ಆಗಿದೆ! ✨" else "Secret Fact Unlocked! ✨"
            coroutineScope.launch {
                delay(1000)
                onNavigateToDetail(site.id)
                toastMessage = null
            }
        } else {
            toastMessage = if (isKannada) "ಅಮಾನ್ಯ QR ಕೋಡ್ ❌" else "Invalid QR Code ❌"
            coroutineScope.launch {
                delay(2000)
                toastMessage = null
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SandstoneCream),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "📷 QR Scanner",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(top = 30.dp, bottom = 8.dp)
        )
        Text(
            text = if (isKannada) "ಸೈಟ್ QR ಕೋಡ್ ಕಡೆಗೆ ತೋರಿಸಿ" else "Point at the site QR code",
            color = TextLight,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Box(
            modifier = Modifier
                .size(280.dp)
                .background(Color.Black, RoundedCornerShape(20.dp))
                .border(2.dp, TempleGold, RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            if (hasCameraPermission) {
                AndroidView(
                    factory = { ctx ->
                        val previewView = PreviewView(ctx)
                        val cameraProviderFuture = ProcessCameraProvider.getInstance(ctx)

                        cameraProviderFuture.addListener({
                            val cameraProvider = cameraProviderFuture.get()
                            val preview = Preview.Builder().build().also {
                                it.setSurfaceProvider(previewView.surfaceProvider)
                            }

                            val options = BarcodeScannerOptions.Builder()
                                .setBarcodeFormats(Barcode.FORMAT_QR_CODE)
                                .build()
                            val scanner = BarcodeScanning.getClient(options)
                            val executor = Executors.newSingleThreadExecutor()

                            val imageAnalysis = ImageAnalysis.Builder()
                                .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                                .build()

                            imageAnalysis.setAnalyzer(executor) { imageProxy ->
                                val mediaImage = imageProxy.image
                                if (mediaImage != null) {
                                    val image = InputImage.fromMediaImage(mediaImage, imageProxy.imageInfo.rotationDegrees)
                                    scanner.process(image)
                                        .addOnSuccessListener { barcodes ->
                                            for (barcode in barcodes) {
                                                barcode.rawValue?.let { value ->
                                                    // Only handle if no toast is showing to prevent multiple scans
                                                    if (toastMessage == null) {
                                                        handleScanResult(value)
                                                    }
                                                }
                                            }
                                        }
                                        .addOnCompleteListener {
                                            imageProxy.close()
                                        }
                                } else {
                                    imageProxy.close()
                                }
                            }

                            try {
                                cameraProvider.unbindAll()
                                cameraProvider.bindToLifecycle(
                                    lifecycleOwner,
                                    CameraSelector.DEFAULT_BACK_CAMERA,
                                    preview,
                                    imageAnalysis
                                )
                            } catch (e: Exception) {
                                e.printStackTrace()
                            }
                        }, ContextCompat.getMainExecutor(ctx))
                        previewView
                    },
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Text(
                    text = "Camera Permission Required",
                    color = White
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
        
        toastMessage?.let {
            Surface(
                color = Color.DarkGray,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = it,
                    color = White,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                )
            }
        } ?: run {
            Text(
                text = if (isKannada) "QR ಕೋಡ್ ಅನ್ನು ಫ್ರೇಮ್ ಒಳಗೆ ಹೊಂದಿಸಿ" else "Align the QR code within the frame",
                color = TextLight
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        
        Text(
            text = if (isKannada) "— ಅಥವಾ ಡೆಮೊ ಪ್ರಯತ್ನಿಸಿ —" else "— or try a demo —",
            color = TextLight,
            style = MaterialTheme.typography.labelSmall
        )
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(viewModel.allSites) { site ->
                OutlinedButton(
                    onClick = { handleScanResult(site.id) },
                    colors = ButtonDefaults.outlinedButtonColors(containerColor = White),
                    border = androidx.compose.foundation.BorderStroke(1.dp, DeepSaffron)
                ) {
                    Text(
                        text = "Scan ${site.id.takeLast(3)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = PrimaryDark
                    )
                }
            }
        }
    }
}
