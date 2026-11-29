package com.mikepenz.hypnoticcanvas

import androidx.compose.ui.graphics.Shader as ComposeShader
import androidx.compose.ui.graphics.asComposeShader
import androidx.compose.ui.graphics.skiaShader
import org.jetbrains.skia.Shader as SkiaShader

internal actual fun SkiaShader.toComposeShader(): ComposeShader = asComposeShader()

internal actual fun ComposeShader.toSkiaShader(): SkiaShader = skiaShader
