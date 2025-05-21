package com.bugtory.white

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun PlatformCameraView(
    modifier: Modifier = Modifier,
    onScanned: (String) -> Unit
)