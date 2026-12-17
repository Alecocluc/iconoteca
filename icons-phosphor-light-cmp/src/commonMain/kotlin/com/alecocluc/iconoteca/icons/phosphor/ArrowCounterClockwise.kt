package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowCounterClockwise: ImageVector
    get() {
        if (_ArrowCounterClockwise != null) {
            return _ArrowCounterClockwise!!
        }
        _ArrowCounterClockwise = ImageVector.Builder(
            name = "ArrowCounterClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 128f)
                arcToRelative(94f, 94f, 0f, false, true, -92.74f, 94f)
                horizontalLineTo(128f)
                arcToRelative(93.43f, 93.43f, 0f, false, true, -64.5f, -25.65f)
                arcToRelative(6f, 6f, 0f, true, true, 8.24f, -8.72f)
                arcTo(82f, 82f, 0f, true, false, 70f, 70f)
                lineToRelative(-0.19f, 0.19f)
                lineTo(39.44f, 98f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(90.34f)
                lineTo(61.63f, 61.4f)
                arcTo(94f, 94f, 0f, false, true, 222f, 128f)
                close()
            }
        }.build()
        return _ArrowCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterClockwise: ImageVector? = null
