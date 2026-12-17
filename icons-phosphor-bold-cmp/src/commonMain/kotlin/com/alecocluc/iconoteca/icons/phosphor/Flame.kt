package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Flame: ImageVector
    get() {
        if (_Flame != null) {
            return _Flame!!
        }
        _Flame = ImageVector.Builder(
            name = "Flame",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176.69f, 48.72f)
                arcToRelative(225f, 225f, 0f, false, false, -42.52f, -35f)
                arcToRelative(12f, 12f, 0f, false, false, -12.34f, 0f)
                arcToRelative(225f, 225f, 0f, false, false, -42.52f, 35f)
                curveTo(51f, 78.47f, 36f, 111.42f, 36f, 144f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                curveTo(220f, 111.42f, 205f, 78.47f, 176.69f, 48.72f)
                close()
                moveTo(100f, 184f)
                curveToRelative(0f, -13.33f, 5.53f, -26.26f, 16.45f, -38.45f)
                arcTo(93f, 93f, 0f, false, true, 128f, 134.72f)
                arcToRelative(93f, 93f, 0f, false, true, 11.55f, 10.83f)
                curveTo(150.47f, 157.74f, 156f, 170.67f, 156f, 184f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                close()
                moveToRelative(79.84f, 3.94f)
                curveToRelative(0.09f, -1.3f, 0.16f, -2.61f, 0.16f, -3.94f)
                curveToRelative(0f, -46.26f, -44f, -73.17f, -45.83f, -74.29f)
                arcToRelative(12f, 12f, 0f, false, false, -12.34f, 0f)
                curveTo(120f, 110.83f, 76f, 137.74f, 76f, 184f)
                curveToRelative(0f, 1.33f, 0.07f, 2.64f, 0.16f, 3.94f)
                arcTo(67.68f, 67.68f, 0f, false, true, 60f, 144f)
                curveToRelative(0f, -26.52f, 12.21f, -52.86f, 36.28f, -78.3f)
                arcTo(213.07f, 213.07f, 0f, false, true, 128f, 38.39f)
                curveTo(145.82f, 50.86f, 196f, 90.71f, 196f, 144f)
                arcTo(67.68f, 67.68f, 0f, false, true, 179.84f, 187.94f)
                close()
            }
        }.build()
        return _Flame!!
    }

@Suppress("ObjectPropertyName")
private var _Flame: ImageVector? = null
