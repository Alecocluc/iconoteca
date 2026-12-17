package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpLeft48: ImageVector
    get() {
        if (_ArrowUpLeft48 != null) {
            return _ArrowUpLeft48!!
        }
        _ArrowUpLeft48 = ImageVector.Builder(
            name = "ArrowUpLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.75f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(10.27f)
                lineToRelative(31.36f, 31.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(8.5f, 10.27f)
                verticalLineToRelative(15.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.25f)
                curveTo(6f, 6.56f, 6.56f, 6f, 7.25f, 6f)
                horizontalLineToRelative(18.5f)
                close()
            }
        }.build()
        return _ArrowUpLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpLeft48: ImageVector? = null
