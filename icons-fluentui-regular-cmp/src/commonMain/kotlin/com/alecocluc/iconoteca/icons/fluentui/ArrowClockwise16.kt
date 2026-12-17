package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowClockwise16: ImageVector
    get() {
        if (_ArrowClockwise16 != null) {
            return _ArrowClockwise16!!
        }
        _ArrowClockwise16 = ImageVector.Builder(
            name = "ArrowClockwise16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 8f)
                arcToRelative(5f, 5f, 0f, false, true, 9f, -3f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1.53f)
                arcTo(5.99f, 5.99f, 0f, false, false, 2f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 11.98f, 0.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, -0.08f)
                arcTo(5f, 5f, 0f, false, true, 3f, 8f)
                close()
            }
        }.build()
        return _ArrowClockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise16: ImageVector? = null
