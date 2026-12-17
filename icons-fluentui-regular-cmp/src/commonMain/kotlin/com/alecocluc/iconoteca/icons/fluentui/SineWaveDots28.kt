package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SineWaveDots28: ImageVector
    get() {
        if (_SineWaveDots28 != null) {
            return _SineWaveDots28!!
        }
        _SineWaveDots28 = ImageVector.Builder(
            name = "SineWaveDots28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                curveToRelative(0.92f, 0f, 1.6f, 0.59f, 2.07f, 1.3f)
                curveToRelative(0.48f, 0.71f, 0.85f, 1.68f, 1.17f, 2.76f)
                curveToRelative(0.62f, 2.16f, 1.07f, 5.03f, 1.5f, 7.82f)
                curveToRelative(0.44f, 2.83f, 0.87f, 5.6f, 1.46f, 7.65f)
                curveToRelative(0.3f, 1.03f, 0.62f, 1.82f, 0.97f, 2.34f)
                curveToRelative(0.35f, 0.52f, 0.63f, 0.63f, 0.83f, 0.63f)
                curveToRelative(0.21f, 0f, 0.5f, -0.12f, 0.89f, -0.65f)
                curveToRelative(0.37f, -0.51f, 0.73f, -1.3f, 1.07f, -2.32f)
                curveToRelative(0.46f, -1.35f, 0.85f, -3f, 1.23f, -4.78f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 1.48f, 0.25f)
                curveToRelative(-0.4f, 1.83f, -0.8f, 3.58f, -1.29f, 5.01f)
                arcToRelative(10.46f, 10.46f, 0f, false, true, -1.28f, 2.72f)
                curveToRelative(-0.5f, 0.7f, -1.19f, 1.27f, -2.1f, 1.27f)
                curveToRelative(-0.92f, 0f, -1.6f, -0.59f, -2.07f, -1.3f)
                curveToRelative(-0.48f, -0.71f, -0.85f, -1.68f, -1.17f, -2.76f)
                curveToRelative(-0.62f, -2.16f, -1.07f, -5.03f, -1.5f, -7.82f)
                arcToRelative(67.81f, 67.81f, 0f, false, false, -1.46f, -7.65f)
                arcToRelative(8.74f, 8.74f, 0f, false, false, -0.97f, -2.34f)
                curveToRelative(-0.35f, -0.52f, -0.63f, -0.63f, -0.83f, -0.63f)
                curveToRelative(-0.2f, 0f, -0.5f, 0.12f, -0.88f, 0.65f)
                arcTo(9.21f, 9.21f, 0f, false, false, 8.04f, 6.5f)
                arcToRelative(45.73f, 45.73f, 0f, false, false, -1.21f, 4.76f)
                arcTo(3.5f, 3.5f, 0f, true, true, 5.35f, 11f)
                curveToRelative(0.38f, -1.81f, 0.8f, -3.54f, 1.27f, -4.97f)
                curveToRelative(0.36f, -1.08f, 0.77f, -2.04f, 1.28f, -2.75f)
                curveTo(8.4f, 2.58f, 9.08f, 2f, 10f, 2f)
                close()
                moveTo(5.5f, 12.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(17f, -1f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _SineWaveDots28!!
    }

@Suppress("ObjectPropertyName")
private var _SineWaveDots28: ImageVector? = null
