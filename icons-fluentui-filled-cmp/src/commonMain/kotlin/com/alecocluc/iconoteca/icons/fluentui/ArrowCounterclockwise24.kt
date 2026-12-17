package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwise24: ImageVector
    get() {
        if (_ArrowCounterclockwise24 != null) {
            return _ArrowCounterclockwise24!!
        }
        _ArrowCounterclockwise24 = ImageVector.Builder(
            name = "ArrowCounterclockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 12f)
                arcTo(7f, 7f, 0f, false, false, 8.4f, 6f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(0.52f)
                arcToRelative(9f, 9f, 0f, true, true, -3.93f, 6.36f)
                arcToRelative(1f, 1f, 0f, true, true, 1.98f, 0.24f)
                arcTo(7f, 7f, 0f, true, false, 19f, 12f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise24: ImageVector? = null
