package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowClockwise28: ImageVector
    get() {
        if (_ArrowClockwise28 != null) {
            return _ArrowClockwise28!!
        }
        _ArrowClockwise28 = ImageVector.Builder(
            name = "ArrowClockwise28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.66f, 7f)
                arcToRelative(9f, 9f, 0f, true, false, 3.3f, 6.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.99f, -0.2f)
                arcTo(11f, 11f, 0f, true, true, 21f, 5.51f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(4.03f)
                arcTo(1f, 1f, 0f, false, true, 22f, 9f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(1.66f)
                close()
            }
        }.build()
        return _ArrowClockwise28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise28: ImageVector? = null
