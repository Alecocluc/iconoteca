package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwise20: ImageVector
    get() {
        if (_ArrowCounterclockwise20 != null) {
            return _ArrowCounterclockwise20!!
        }
        _ArrowCounterclockwise20 = ImageVector.Builder(
            name = "ArrowCounterclockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 10f)
                arcTo(6f, 6f, 0f, false, false, 5.53f, 6f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1.6f)
                arcToRelative(7f, 7f, 0f, true, true, -1.98f, 4.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0.08f)
                lineTo(4f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise20: ImageVector? = null
