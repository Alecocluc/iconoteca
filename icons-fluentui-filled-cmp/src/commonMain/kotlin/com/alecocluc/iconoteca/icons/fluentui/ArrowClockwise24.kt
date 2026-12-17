package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowClockwise24: ImageVector
    get() {
        if (_ArrowClockwise24 != null) {
            return _ArrowClockwise24!!
        }
        _ArrowClockwise24 = ImageVector.Builder(
            name = "ArrowClockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 12f)
                arcToRelative(7f, 7f, 0f, false, true, 10.6f, -6f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(0.52f)
                arcToRelative(9f, 9f, 0f, true, false, 3.93f, 6.36f)
                arcToRelative(1f, 1f, 0f, true, false, -1.98f, 0.24f)
                arcTo(7f, 7f, 0f, true, true, 5f, 12f)
                close()
            }
        }.build()
        return _ArrowClockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise24: ImageVector? = null
