package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WaveSquare: ImageVector
    get() {
        if (_WaveSquare != null) {
            return _WaveSquare!!
        }
        _WaveSquare = ImageVector.Builder(
            name = "WaveSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(76f)
                horizontalLineTo(28f)
                verticalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(180f)
                horizontalLineToRelative(96f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _WaveSquare!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSquare: ImageVector? = null
