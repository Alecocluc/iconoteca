package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WaveSquare: ImageVector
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
                moveTo(244f, 128f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(84f)
                horizontalLineTo(36f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 24f, 60f)
                horizontalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(172f)
                horizontalLineToRelative(80f)
                verticalLineTo(128f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _WaveSquare!!
    }

@Suppress("ObjectPropertyName")
private var _WaveSquare: ImageVector? = null
