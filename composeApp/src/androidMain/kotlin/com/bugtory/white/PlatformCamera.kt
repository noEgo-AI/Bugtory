package com.bugtory.white

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.LocalLifecycleOwner

@Composable
actual fun PlatformCameraView(
    modifier: Modifier,
    onScanned: (String) -> Unit
) {
    val lifecycleOwner = LocalLifecycleOwner.current
    CameraScreen(
        modifier = modifier,
        lifecycleOwner = lifecycleOwner,
        onBarcodeScanned = onScanned
    )
}