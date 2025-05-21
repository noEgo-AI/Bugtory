package com.bugtory.white

import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun PlatformCameraView(
    modifier: Modifier,
    onScanned: (String) -> Unit
) {
    Text("카메라는 Android에서만 지원됩니다", modifier = modifier)
}