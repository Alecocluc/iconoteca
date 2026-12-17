package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Rocket: ImageVector
    get() {
        if (_Rocket != null) {
            return _Rocket!!
        }
        _Rocket = ImageVector.Builder(
            name = "Rocket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(156f, 224f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(32f)
                arcTo(12f, 12f, 0f, false, true, 156f, 224f)
                close()
                moveTo(128f, 116f)
                arcToRelative(16f, 16f, 0f, true, false, -16f, -16f)
                arcTo(16f, 16f, 0f, false, false, 128f, 116f)
                close()
                moveToRelative(99.53f, 40.7f)
                lineToRelative(-12.36f, 55.63f)
                arcToRelative(19.9f, 19.9f, 0f, false, true, -12.88f, 14.53f)
                arcTo(20.16f, 20.16f, 0f, false, true, 195.6f, 228f)
                arcToRelative(19.87f, 19.87f, 0f, false, true, -12.29f, -4.27f)
                lineTo(157.17f, 204f)
                horizontalLineTo(98.83f)
                lineTo(72.69f, 223.74f)
                arcTo(19.87f, 19.87f, 0f, false, true, 60.4f, 228f)
                arcToRelative(20.16f, 20.16f, 0f, false, true, -6.69f, -1.15f)
                arcToRelative(19.9f, 19.9f, 0f, false, true, -12.88f, -14.53f)
                lineTo(28.47f, 156.7f)
                arcToRelative(20.1f, 20.1f, 0f, false, true, 4.16f, -17.14f)
                lineToRelative(27.83f, -33.4f)
                arcTo(127f, 127f, 0f, false, true, 69.11f, 69.7f)
                curveToRelative(13.27f, -33.25f, 37f, -54.1f, 46.64f, -61.52f)
                arcToRelative(20f, 20f, 0f, false, true, 24.5f, 0f)
                curveToRelative(9.6f, 7.42f, 33.37f, 28.27f, 46.64f, 61.52f)
                arcToRelative(127f, 127f, 0f, false, true, 8.65f, 36.46f)
                lineToRelative(27.83f, 33.4f)
                arcTo(20.1f, 20.1f, 0f, false, true, 227.53f, 156.7f)
                close()
                moveTo(101.79f, 180f)
                horizontalLineToRelative(52.42f)
                curveToRelative(19.51f, -35.7f, 23f, -69.78f, 10.39f, -101.4f)
                curveTo(154.4f, 53f, 136.2f, 35.9f, 128f, 29.12f)
                curveTo(119.8f, 35.9f, 101.6f, 53f, 91.4f, 78.6f)
                curveTo(78.78f, 110.22f, 82.28f, 144.3f, 101.79f, 180f)
                close()
                moveToRelative(-22.55f, 8.72f)
                arcToRelative(168f, 168f, 0f, false, true, -16.92f, -47.3f)
                lineToRelative(-10f, 12f)
                lineToRelative(10.58f, 47.64f)
                close()
                moveToRelative(124.43f, -35.31f)
                lineToRelative(-10f, -12f)
                arcToRelative(168f, 168f, 0f, false, true, -16.92f, 47.3f)
                lineToRelative(16.33f, 12.33f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
