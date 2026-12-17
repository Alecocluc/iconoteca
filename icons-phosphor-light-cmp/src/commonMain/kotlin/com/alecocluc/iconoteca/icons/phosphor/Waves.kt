package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Waves: ImageVector
    get() {
        if (_Waves != null) {
            return _Waves!!
        }
        _Waves = ImageVector.Builder(
            name = "Waves",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.74f, 76.21f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.45f)
                curveTo(36.48f, 67f, 53.9f, 50f, 88f, 50f)
                curveToRelative(17.81f, 0f, 30.79f, 8.65f, 43.33f, 17f)
                curveToRelative(11.56f, 7.71f, 22.49f, 15f, 36.67f, 15f)
                curveToRelative(15.08f, 0f, 26.17f, -3.87f, 32.82f, -7.12f)
                arcToRelative(45.82f, 45.82f, 0f, false, false, 11f, -7.15f)
                arcToRelative(6f, 6f, 0f, false, true, 8.46f, 8.51f)
                curveTo(219.52f, 77f, 202.1f, 94f, 168f, 94f)
                curveToRelative(-17.82f, 0f, -30.79f, -8.65f, -43.33f, -17f)
                curveTo(113.11f, 69.28f, 102.18f, 62f, 88f, 62f)
                curveToRelative(-15.08f, 0f, -26.17f, 3.87f, -32.82f, 7.12f)
                arcToRelative(45.82f, 45.82f, 0f, false, false, -11f, 7.15f)
                arcTo(6f, 6f, 0f, false, true, 35.74f, 76.21f)
                close()
                moveToRelative(176f, 47.52f)
                arcToRelative(45.82f, 45.82f, 0f, false, true, -11f, 7.15f)
                curveTo(194.17f, 134.13f, 183.08f, 138f, 168f, 138f)
                curveToRelative(-14.18f, 0f, -25.11f, -7.28f, -36.67f, -15f)
                curveToRelative(-12.54f, -8.36f, -25.52f, -17f, -43.33f, -17f)
                curveToRelative(-34.1f, 0f, -51.52f, 17f, -52.25f, 17.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.46f, 8.51f)
                arcToRelative(45.82f, 45.82f, 0f, false, true, 11f, -7.15f)
                curveTo(61.83f, 121.87f, 72.92f, 118f, 88f, 118f)
                curveToRelative(14.18f, 0f, 25.11f, 7.28f, 36.67f, 15f)
                curveToRelative(12.54f, 8.36f, 25.51f, 17f, 43.33f, 17f)
                curveToRelative(34.1f, 0f, 51.52f, -17f, 52.25f, -17.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.46f, -8.51f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(45.82f, 45.82f, 0f, false, true, -11f, 7.15f)
                curveTo(194.17f, 190.13f, 183.08f, 194f, 168f, 194f)
                curveToRelative(-14.18f, 0f, -25.11f, -7.28f, -36.67f, -15f)
                curveToRelative(-12.54f, -8.36f, -25.52f, -17f, -43.33f, -17f)
                curveToRelative(-34.1f, 0f, -51.52f, 17f, -52.25f, 17.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.46f, 8.51f)
                arcToRelative(45.82f, 45.82f, 0f, false, true, 11f, -7.15f)
                curveTo(61.83f, 177.87f, 72.92f, 174f, 88f, 174f)
                curveToRelative(14.18f, 0f, 25.11f, 7.28f, 36.67f, 15f)
                curveToRelative(12.54f, 8.36f, 25.51f, 17f, 43.33f, 17f)
                curveToRelative(34.1f, 0f, 51.52f, -17f, 52.25f, -17.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.46f, -8.51f)
                close()
            }
        }.build()
        return _Waves!!
    }

@Suppress("ObjectPropertyName")
private var _Waves: ImageVector? = null
