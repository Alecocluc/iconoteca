package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Scooter: ImageVector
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
                moveTo(212f, 140f)
                arcToRelative(31.29f, 31.29f, 0f, false, false, -6.24f, 0.62f)
                lineToRelative(-11.82f, -35.46f)
                horizontalLineToRelative(0f)
                lineTo(171.79f, 38.74f)
                arcTo(4f, 4f, 0f, false, false, 168f, 36f)
                horizontalLineTo(136f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(29.12f)
                lineToRelative(20.54f, 61.63f)
                lineTo(134f, 172f)
                horizontalLineTo(76f)
                arcToRelative(32f, 32f, 0f, true, false, -1f, 8f)
                horizontalLineToRelative(61f)
                arcToRelative(4f, 4f, 0f, false, false, 3.16f, -1.54f)
                lineToRelative(49.54f, -63.7f)
                lineToRelative(9.47f, 28.39f)
                arcTo(32f, 32f, 0f, true, false, 212f, 140f)
                close()
                moveTo(44f, 196f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 44f, 196f)
                close()
                moveToRelative(168f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 212f, 196f)
                close()
            }
        }.build()
        return _Scooter!!
    }

@Suppress("ObjectPropertyName")
private var _Scooter: ImageVector? = null
