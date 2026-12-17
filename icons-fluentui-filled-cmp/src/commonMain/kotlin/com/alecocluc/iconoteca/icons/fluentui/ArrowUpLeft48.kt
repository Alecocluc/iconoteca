package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpLeft48: ImageVector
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
                moveTo(25.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineTo(11.12f)
                lineToRelative(30.44f, 30.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineTo(9f, 11.12f)
                verticalLineTo(25.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-18f)
                curveTo(6f, 6.67f, 6.67f, 6f, 7.5f, 6f)
                horizontalLineToRelative(18f)
                close()
            }
        }.build()
        return _ArrowUpLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpLeft48: ImageVector? = null
