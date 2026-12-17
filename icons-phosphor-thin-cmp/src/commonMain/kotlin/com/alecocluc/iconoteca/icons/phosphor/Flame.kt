package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Flame: ImageVector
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
                moveTo(170.9f, 54.24f)
                arcToRelative(216.79f, 216.79f, 0f, false, false, -40.84f, -33.67f)
                arcToRelative(4f, 4f, 0f, false, false, -4.12f, 0f)
                arcTo(216.79f, 216.79f, 0f, false, false, 85.1f, 54.24f)
                curveTo(58.21f, 82.48f, 44f, 113.51f, 44f, 144f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                curveTo(212f, 113.51f, 197.79f, 82.48f, 170.9f, 54.24f)
                close()
                moveTo(92f, 184f)
                curveToRelative(0f, -32.11f, 28.07f, -53.75f, 36f, -59.21f)
                curveToRelative(7.93f, 5.47f, 36f, 27.1f, 36f, 59.21f)
                arcToRelative(36f, 36f, 0f, false, true, -72f, 0f)
                close()
                moveToRelative(69.94f, 28f)
                arcTo(43.82f, 43.82f, 0f, false, false, 172f, 184f)
                curveToRelative(0f, -41.78f, -40.23f, -66.4f, -41.94f, -67.43f)
                arcToRelative(4f, 4f, 0f, false, false, -4.12f, 0f)
                curveTo(124.23f, 117.6f, 84f, 142.22f, 84f, 184f)
                arcToRelative(43.82f, 43.82f, 0f, false, false, 10.06f, 28f)
                arcTo(76.07f, 76.07f, 0f, false, true, 52f, 144f)
                curveToRelative(0f, -62.48f, 63.64f, -107.17f, 76f, -115.26f)
                curveToRelative(12.36f, 8.09f, 76f, 52.78f, 76f, 115.26f)
                arcTo(76.07f, 76.07f, 0f, false, true, 161.94f, 212f)
                close()
            }
        }.build()
        return _Flame!!
    }

@Suppress("ObjectPropertyName")
private var _Flame: ImageVector? = null
