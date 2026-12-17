package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WaveSquare: ImageVector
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
                moveTo(238f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(78f)
                horizontalLineTo(30f)
                verticalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineTo(178f)
                horizontalLineToRelative(92f)
                verticalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _WaveSquare!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSquare: ImageVector? = null
