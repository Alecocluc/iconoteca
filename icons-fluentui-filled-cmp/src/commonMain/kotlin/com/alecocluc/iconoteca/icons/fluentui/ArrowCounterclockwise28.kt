package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowCounterclockwise28: ImageVector
    get() {
        if (_ArrowCounterclockwise28 != null) {
            return _ArrowCounterclockwise28!!
        }
        _ArrowCounterclockwise28 = ImageVector.Builder(
            name = "ArrowCounterclockwise28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.34f, 7f)
                arcToRelative(9f, 9f, 0f, true, true, -3.3f, 6.1f)
                arcToRelative(1f, 1f, 0f, false, false, -1.99f, -0.2f)
                arcTo(11f, 11f, 0f, true, false, 7f, 5.51f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(3.99f)
                arcTo(1f, 1f, 0f, false, false, 6f, 9f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(8.34f)
                close()
            }
        }.build()
        return _ArrowCounterclockwise28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwise28: ImageVector? = null
