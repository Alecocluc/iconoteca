package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Alien: ImageVector
    get() {
        if (_Alien != null) {
            return _Alien!!
        }
        _Alien = ImageVector.Builder(
            name = "Alien",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcToRelative(92.1f, 92.1f, 0f, false, false, -92f, 92f)
                curveToRelative(0f, 23.19f, 12.26f, 53.33f, 32.8f, 80.63f)
                curveTo(84.58f, 213.6f, 108.41f, 236f, 128f, 236f)
                reflectiveCurveToRelative(43.42f, -22.4f, 59.2f, -43.37f)
                curveTo(207.74f, 165.33f, 220f, 135.19f, 220f, 112f)
                arcTo(92.1f, 92.1f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(52.8f, 167.82f)
                curveTo(162.44f, 212.23f, 141.71f, 228f, 128f, 228f)
                reflectiveCurveToRelative(-34.44f, -15.77f, -52.8f, -40.18f)
                curveTo(56f, 162.24f, 44f, 133.19f, 44f, 112f)
                arcToRelative(84f, 84f, 0f, false, true, 168f, 0f)
                curveTo(212f, 133.19f, 200.05f, 162.24f, 180.8f, 187.82f)
                close()
                moveTo(116f, 136f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, 36f)
                arcTo(12f, 12f, 0f, false, false, 116f, 136f)
                close()
                moveToRelative(-12f, 4f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, 28f)
                arcTo(4f, 4f, 0f, false, true, 104f, 140f)
                close()
                moveToRelative(72f, -40f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                arcTo(12f, 12f, 0f, false, false, 176f, 100f)
                close()
                moveToRelative(-24f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcTo(28f, 28f, 0f, false, true, 152f, 140f)
                close()
                moveToRelative(-4f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(32f)
                arcTo(4f, 4f, 0f, false, true, 148f, 184f)
                close()
            }
        }.build()
        return _Alien!!
    }

@Suppress("ObjectPropertyName")
private var _Alien: ImageVector? = null
