package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShieldSlash: ImageVector
    get() {
        if (_ShieldSlash != null) {
            return _ShieldSlash!!
        }
        _ShieldSlash = ImageVector.Builder(
            name = "ShieldSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 56f)
                verticalLineTo(114.8f)
                arcToRelative(138.72f, 138.72f, 0f, false, true, -7.77f, 46.8f)
                arcToRelative(12f, 12f, 0f, true, true, -22.6f, -8.08f)
                arcTo(114.62f, 114.62f, 0f, false, false, 204f, 114.8f)
                verticalLineTo(60f)
                horizontalLineTo(109.33f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -24f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 56f)
                close()
                moveTo(216.88f, 207.93f)
                arcToRelative(12f, 12f, 0f, true, true, -17.76f, 16.15f)
                lineToRelative(-11.74f, -12.92f)
                arcTo(151.78f, 151.78f, 0f, false, true, 134.24f, 243f)
                arcToRelative(19.63f, 19.63f, 0f, false, true, -12.49f, 0f)
                curveTo(106.1f, 237.78f, 28f, 207.16f, 28f, 114.8f)
                verticalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, true, 8f, -16f)
                arcToRelative(12f, 12f, 0f, false, true, 20.87f, -8.1f)
                close()
                moveToRelative(-45.64f, -14.52f)
                lineTo(52f, 62.24f)
                verticalLineTo(114.8f)
                curveToRelative(0f, 73.56f, 60.53f, 99.53f, 76f, 105f)
                arcTo(126.88f, 126.88f, 0f, false, false, 171.24f, 193.41f)
                close()
            }
        }.build()
        return _ShieldSlash!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldSlash: ImageVector? = null
