package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SineWaveDots20: ImageVector
    get() {
        if (_SineWaveDots20 != null) {
            return _SineWaveDots20!!
        }
        _SineWaveDots20 = ImageVector.Builder(
            name = "SineWaveDots20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 2f)
                curveToRelative(0.63f, 0f, 1.1f, 0.37f, 1.44f, 0.86f)
                curveToRelative(0.34f, 0.47f, 0.6f, 1.12f, 0.81f, 1.84f)
                curveToRelative(0.43f, 1.45f, 0.71f, 3.36f, 1f, 5.23f)
                curveToRelative(0.28f, 1.88f, 0.55f, 3.72f, 0.96f, 5.08f)
                curveToRelative(0.2f, 0.69f, 0.42f, 1.21f, 0.66f, 1.56f)
                curveToRelative(0.24f, 0.33f, 0.45f, 0.43f, 0.63f, 0.43f)
                curveToRelative(0.16f, 0f, 0.33f, -0.07f, 0.53f, -0.31f)
                curveToRelative(0.21f, -0.25f, 0.41f, -0.63f, 0.6f, -1.16f)
                curveToRelative(0.34f, -0.96f, 0.59f, -2.24f, 0.82f, -3.66f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 1f, 0.12f)
                arcToRelative(23.7f, 23.7f, 0f, false, true, -0.88f, 3.87f)
                arcToRelative(4.8f, 4.8f, 0f, false, true, -0.77f, 1.47f)
                curveToRelative(-0.33f, 0.4f, -0.76f, 0.67f, -1.3f, 0.67f)
                curveToRelative(-0.63f, 0f, -1.1f, -0.37f, -1.44f, -0.86f)
                arcToRelative(6.39f, 6.39f, 0f, false, true, -0.81f, -1.84f)
                curveToRelative(-0.43f, -1.45f, -0.72f, -3.36f, -1f, -5.23f)
                arcTo(41.65f, 41.65f, 0f, false, false, 8.54f, 5f)
                curveToRelative(-0.2f, -0.69f, -0.42f, -1.21f, -0.66f, -1.56f)
                curveTo(7.64f, 3.1f, 7.43f, 3f, 7.25f, 3f)
                curveToRelative(-0.16f, 0f, -0.33f, 0.07f, -0.53f, 0.31f)
                curveToRelative(-0.21f, 0.25f, -0.41f, 0.63f, -0.6f, 1.16f)
                curveToRelative(-0.34f, 0.95f, -0.6f, 2.24f, -0.82f, 3.66f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -1f, -0.12f)
                curveToRelative(0.24f, -1.44f, 0.5f, -2.82f, 0.88f, -3.87f)
                curveToRelative(0.2f, -0.58f, 0.45f, -1.1f, 0.77f, -1.47f)
                curveToRelative(0.33f, -0.4f, 0.76f, -0.67f, 1.3f, -0.67f)
                close()
                moveTo(4.5f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(11f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _SineWaveDots20!!
    }

@Suppress("ObjectPropertyName")
private var _SineWaveDots20: ImageVector? = null
