package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Scooter: ImageVector
    get() {
        if (_Scooter != null) {
            return _Scooter!!
        }
        _Scooter = ImageVector.Builder(
            name = "Scooter",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 172f)
                arcToRelative(32f, 32f, 0f, true, true, -49.38f, -26.85f)
                lineToRelative(-7.35f, -22f)
                lineToRelative(-45f, 57.8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 184f)
                horizontalLineTo(73.66f)
                arcToRelative(32f, 32f, 0f, true, true, 2.08f, -16f)
                horizontalLineToRelative(56.35f)
                lineToRelative(49.1f, -63.13f)
                lineTo(162.23f, 48f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 7.59f, 5.47f)
                lineTo(209.8f, 140.08f)
                curveToRelative(0.72f, -0.05f, 1.46f, -0.08f, 2.2f, -0.08f)
                arcTo(32f, 32f, 0f, false, true, 244f, 172f)
                close()
            }
        }.build()
        return _Scooter!!
    }

@Suppress("ObjectPropertyName")
private var _Scooter: ImageVector? = null
