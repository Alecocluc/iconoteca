package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowClockwise20: ImageVector
    get() {
        if (_ArrowClockwise20 != null) {
            return _ArrowClockwise20!!
        }
        _ArrowClockwise20 = ImageVector.Builder(
            name = "ArrowClockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 10f)
                arcToRelative(6f, 6f, 0f, false, true, 10.47f, -4f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.6f)
                arcToRelative(7f, 7f, 0f, true, false, 1.98f, 4.36f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0.08f)
                lineTo(16f, 10f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
            }
        }.build()
        return _ArrowClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise20: ImageVector? = null
