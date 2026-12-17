package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SineWaveDots24: ImageVector
    get() {
        if (_SineWaveDots24 != null) {
            return _SineWaveDots24!!
        }
        _SineWaveDots24 = ImageVector.Builder(
            name = "SineWaveDots24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.6f, 1.98f)
                curveToRelative(0.86f, 0f, 1.48f, 0.5f, 1.92f, 1.12f)
                curveToRelative(0.43f, 0.6f, 0.75f, 1.43f, 1.02f, 2.32f)
                curveToRelative(0.52f, 1.8f, 0.88f, 4.17f, 1.22f, 6.47f)
                curveToRelative(0.35f, 2.33f, 0.7f, 4.58f, 1.18f, 6.25f)
                curveToRelative(0.25f, 0.84f, 0.52f, 1.47f, 0.8f, 1.87f)
                curveToRelative(0.28f, 0.4f, 0.5f, 0.47f, 0.65f, 0.47f)
                curveToRelative(0.14f, 0f, 0.31f, -0.06f, 0.54f, -0.33f)
                curveToRelative(0.24f, -0.28f, 0.48f, -0.74f, 0.7f, -1.38f)
                curveToRelative(0.46f, -1.29f, 0.8f, -3.07f, 1.1f, -5.04f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(3f, 3f, 0f, true, true, 1.52f, 0.27f)
                curveToRelative(-0.3f, 1.95f, -0.66f, 3.86f, -1.17f, 5.3f)
                arcToRelative(6.08f, 6.08f, 0f, false, true, -0.98f, 1.85f)
                curveToRelative(-0.42f, 0.5f, -0.99f, 0.88f, -1.72f, 0.88f)
                curveToRelative(-0.85f, 0f, -1.47f, -0.5f, -1.9f, -1.12f)
                arcToRelative(8.03f, 8.03f, 0f, false, true, -1.03f, -2.32f)
                curveToRelative(-0.52f, -1.8f, -0.88f, -4.17f, -1.22f, -6.47f)
                arcToRelative(51.26f, 51.26f, 0f, false, false, -1.18f, -6.25f)
                arcToRelative(6.58f, 6.58f, 0f, false, false, -0.8f, -1.87f)
                curveToRelative(-0.28f, -0.4f, -0.5f, -0.47f, -0.65f, -0.47f)
                curveToRelative(-0.14f, 0f, -0.31f, 0.06f, -0.54f, 0.33f)
                curveToRelative(-0.24f, 0.28f, -0.48f, 0.74f, -0.7f, 1.38f)
                arcToRelative(30.53f, 30.53f, 0f, false, false, -1.1f, 5.04f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(3f, 3f, 0f, true, true, -1.52f, -0.26f)
                curveToRelative(0.3f, -1.95f, 0.66f, -3.86f, 1.17f, -5.3f)
                curveToRelative(0.25f, -0.7f, 0.57f, -1.36f, 0.98f, -1.85f)
                curveToRelative(0.42f, -0.5f, 0.99f, -0.88f, 1.72f, -0.88f)
                close()
                moveTo(5f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(14f, -2f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _SineWaveDots24!!
    }

@Suppress("ObjectPropertyName")
private var _SineWaveDots24: ImageVector? = null
