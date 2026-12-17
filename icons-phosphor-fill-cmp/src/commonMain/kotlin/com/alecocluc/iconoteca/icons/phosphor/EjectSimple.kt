package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.EjectSimple: ImageVector
    get() {
        if (_EjectSimple != null) {
            return _EjectSimple!!
        }
        _EjectSimple = ImageVector.Builder(
            name = "EjectSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, true, true, 0f, -16f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
                moveTo(40.09f, 168f)
                horizontalLineTo(215.91f)
                arcToRelative(16.1f, 16.1f, 0f, false, false, 12.48f, -26.23f)
                lineTo(146.74f, 40.94f)
                arcToRelative(24.11f, 24.11f, 0f, false, false, -37.48f, 0f)
                lineTo(27.61f, 141.77f)
                arcTo(16.1f, 16.1f, 0f, false, false, 40.09f, 168f)
                close()
            }
        }.build()
        return _EjectSimple!!
    }

@Suppress("ObjectPropertyName")
private var _EjectSimple: ImageVector? = null
