package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Alien: ImageVector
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
                moveTo(128f, 12f)
                arcTo(100.11f, 100.11f, 0f, false, false, 28f, 112f)
                curveToRelative(0f, 24.86f, 12.86f, 56.8f, 34.41f, 85.44f)
                curveTo(70.63f, 208.36f, 99.64f, 244f, 128f, 244f)
                reflectiveCurveToRelative(57.37f, -35.64f, 65.59f, -46.56f)
                curveTo(215.14f, 168.8f, 228f, 136.86f, 228f, 112f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 12f)
                close()
                moveToRelative(46.41f, 171f)
                curveToRelative(-13.83f, 18.38f, -34.21f, 37f, -46.41f, 37f)
                reflectiveCurveToRelative(-32.58f, -18.61f, -46.41f, -37f)
                curveTo(63.34f, 158.75f, 52f, 131.54f, 52f, 112f)
                arcToRelative(76f, 76f, 0f, false, true, 152f, 0f)
                curveTo(204f, 131.54f, 192.66f, 158.75f, 174.41f, 183f)
                close()
                moveTo(104f, 148f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, 36f)
                arcTo(12f, 12f, 0f, false, true, 104f, 148f)
                close()
                moveToRelative(84f, -36f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                arcTo(12f, 12f, 0f, false, true, 188f, 112f)
                close()
                moveToRelative(-36f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(24f)
                arcTo(12f, 12f, 0f, false, true, 152f, 184f)
                close()
            }
        }.build()
        return _Alien!!
    }

@Suppress("ObjectPropertyName")
private var _Alien: ImageVector? = null
