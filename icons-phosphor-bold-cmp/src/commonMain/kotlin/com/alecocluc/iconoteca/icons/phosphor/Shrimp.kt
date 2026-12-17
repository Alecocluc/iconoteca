package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Shrimp: ImageVector
    get() {
        if (_Shrimp != null) {
            return _Shrimp!!
        }
        _Shrimp = ImageVector.Builder(
            name = "Shrimp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 60f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(84f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96.9f)
                curveTo(50.43f, 68f, 12.34f, 105.4f, 12f, 151.37f)
                arcTo(84f, 84f, 0f, false, false, 96f, 236f)
                horizontalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(124f)
                verticalLineTo(196f)
                horizontalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcToRelative(76.1f, 76.1f, 0f, false, false, 75.58f, -68.07f)
                arcTo(32f, 32f, 0f, false, false, 244f, 60f)
                close()
                moveTo(96.9f, 92f)
                horizontalLineTo(100f)
                verticalLineToRelative(42.34f)
                arcToRelative(32.2f, 32.2f, 0f, false, false, -12.65f, 9.27f)
                lineToRelative(-44f, -20f)
                arcTo(61.19f, 61.19f, 0f, false, true, 96.9f, 92f)
                close()
                moveTo(36f, 151.54f)
                curveToRelative(0f, -1.61f, 0.11f, -3.21f, 0.25f, -4.79f)
                lineToRelative(43.87f, 19.94f)
                arcToRelative(30.18f, 30.18f, 0f, false, false, 0.66f, 4.29f)
                lineTo(51.31f, 192f)
                arcTo(59.54f, 59.54f, 0f, false, true, 36f, 151.54f)
                close()
                moveTo(96f, 212f)
                arcToRelative(59.8f, 59.8f, 0f, false, true, -24.23f, -5.09f)
                lineToRelative(22.66f, -16.18f)
                arcToRelative(32.47f, 32.47f, 0f, false, false, 5.57f, 2.93f)
                verticalLineTo(212f)
                close()
                moveToRelative(56f, -80f)
                horizontalLineTo(124f)
                verticalLineTo(92f)
                horizontalLineToRelative(78.6f)
                arcTo(52.08f, 52.08f, 0f, false, true, 152f, 132f)
                close()
            }
        }.build()
        return _Shrimp!!
    }

@Suppress("ObjectPropertyName")
private var _Shrimp: ImageVector? = null
