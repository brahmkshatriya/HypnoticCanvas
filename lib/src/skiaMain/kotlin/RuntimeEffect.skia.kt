package com.mikepenz.hypnoticcanvas

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shader as ComposeShader
import androidx.compose.ui.graphics.ShaderBrush
import com.mikepenz.hypnoticcanvas.shaders.Shader
import org.jetbrains.skia.RuntimeShaderBuilder
import org.jetbrains.skia.Shader as SkiaShader

internal expect fun SkiaShader.toComposeShader(): ComposeShader

internal expect fun ComposeShader.toSkiaShader(): SkiaShader

class NonAndroidRuntimeEffect(shader: Shader) : RuntimeEffect {
    private val compositeRuntimeEffect = org.jetbrains.skia.RuntimeEffect.makeForShader(shader.sksl)
    private val compositeShaderBuilder = RuntimeShaderBuilder(compositeRuntimeEffect)

    override val supported: Boolean = true
    override var ready: Boolean = false

    override fun setFloatUniform(name: String, value1: Float) {
        compositeShaderBuilder.uniform(name, value1)
    }

    override fun setFloatUniform(name: String, value1: Float, value2: Float) {
        compositeShaderBuilder.uniform(name, value1, value2)
    }

    override fun setFloatUniform(name: String, value1: Float, value2: Float, value3: Float) {
        compositeShaderBuilder.uniform(name, value1, value2, value3)
    }

    override fun setFloatUniform(name: String, values: FloatArray) {
        compositeShaderBuilder.uniform(name, values)
    }

    override fun setShaderUniform(name: String, shader: ComposeShader) {
        compositeShaderBuilder.child(name, shader.toSkiaShader())
    }

    override fun update(shader: Shader, time: Float, width: Float, height: Float) {
        shader.applyUniforms(this, time, width, height)
        ready = width > 0 && height > 0
    }

    override fun build(): Brush {
        return ShaderBrush(compositeShaderBuilder.makeShader().toComposeShader())
    }
}

internal actual fun buildEffect(shader: Shader): RuntimeEffect = NonAndroidRuntimeEffect(shader)
